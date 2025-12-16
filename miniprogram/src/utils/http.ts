import { runtimeConfig } from "../config/runtime"

type ApiResponse<T> = {
  code: number
  message: string
  data: T
}

let authToken = ""

export function setAuthToken(token: string) {
  authToken = token
}

export function clearAuth() {
  authToken = ""
}

function getBaseUrl() {
  const baseUrl = runtimeConfig.baseUrl
  if (!baseUrl) throw new Error("请在配置中设置 baseUrl")
  return baseUrl.replace(/\/+$/, "")
}

function buildHeaders(extra?: Record<string, string>) {
  const headers: Record<string, string> = { ...(extra || {}) }
  if (!authToken) {
    const stored = wx.getStorageSync("auth_token") as string
    if (stored) authToken = stored
  }
  if (authToken) headers["x-auth-token"] = authToken
  return headers
}

export function apiGet<T>(path: string, query: Record<string, string | number>) {
  return request<T>({ method: "GET", path, query })
}

export function apiPost<T = unknown>(path: string, body: unknown) {
  return request<T>({ method: "POST", path, body })
}

export function apiPatch<T = unknown>(path: string, body: unknown) {
  return request<T>({ method: "PATCH", path, body })
}

export function apiDelete<T = unknown>(path: string) {
  return request<T>({ method: "DELETE", path })
}

type RequestArgs = {
  method: "GET" | "POST" | "PATCH" | "DELETE"
  path: string
  query?: Record<string, string | number>
  body?: unknown
}

function request<T>(args: RequestArgs): Promise<T> {
  const url = buildUrl(getBaseUrl(), args.path, args.query)
  return new Promise<T>((resolve, reject) => {
    wx.request({
      url,
      method: args.method,
      header: buildHeaders({ "content-type": "application/json" }),
      data: args.body ?? undefined,
      success: (res) => {
        const data = res.data as ApiResponse<T>
        if (!data || typeof data.code !== "number") {
          reject(new Error("接口返回格式不正确"))
          return
        }
        if (data.code !== 0) {
          reject(new Error(data.message || "请求失败"))
          return
        }
        resolve(data.data)
      },
      fail: (err) => reject(new Error(err.errMsg || "网络错误"))
    })
  })
}

function buildUrl(baseUrl: string, path: string, query?: Record<string, string | number>) {
  const cleanPath = path.startsWith("/") ? path : `/${path}`
  const queryString = buildQueryString(query)
  return `${baseUrl}${cleanPath}${queryString ? `?${queryString}` : ""}`
}

function buildQueryString(query?: Record<string, string | number>) {
  if (!query) return ""
  const parts: string[] = []
  for (const [k, v] of Object.entries(query)) {
    if (String(v ?? "") === "") continue
    parts.push(`${encodeURIComponent(k)}=${encodeURIComponent(String(v))}`)
  }
  return parts.join("&")
}

export function uploadImage(path: string, filePath: string): Promise<{ url: string }> {
  const url = getBaseUrl() + (path.startsWith("/") ? path : `/${path}`)
  return new Promise((resolve, reject) => {
    wx.uploadFile({
      url,
      filePath,
      name: "file",
      header: buildHeaders(),
      success: (res) => {
        try {
          const data = JSON.parse(res.data) as ApiResponse<{ url: string }>
          if (data.code !== 0) {
            reject(new Error(data.message || "上传失败"))
            return
          }
          resolve(data.data)
        } catch {
          reject(new Error("上传返回格式不正确"))
        }
      },
      fail: (err) => reject(new Error(err.errMsg || "上传失败"))
    })
  })
}
