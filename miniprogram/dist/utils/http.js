const { runtimeConfig } = require("../config/runtime")

let authToken = ""

function setAuthToken(token) {
  authToken = token || ""
}

function clearAuth() {
  authToken = ""
}

function getBaseUrl() {
  const baseUrl = runtimeConfig.baseUrl
  if (!baseUrl) throw new Error("请在配置中设置 baseUrl")
  return baseUrl.replace(/\/+$/, "")
}

function buildHeaders(extra) {
  const headers = Object.assign({}, extra || {})
  if (!authToken) {
    const stored = wx.getStorageSync("auth_token")
    if (stored) authToken = stored
  }
  if (authToken) headers["x-auth-token"] = authToken
  return headers
}

function apiGet(path, query) {
  return request({ method: "GET", path, query })
}

function apiPost(path, body) {
  return request({ method: "POST", path, body })
}

function apiPatch(path, body) {
  return request({ method: "PATCH", path, body })
}

function apiDelete(path) {
  return request({ method: "DELETE", path })
}

function request(args) {
  const url = buildUrl(getBaseUrl(), args.path, args.query)
  return new Promise((resolve, reject) => {
    wx.request({
      url,
      method: args.method,
      header: buildHeaders({ "content-type": "application/json" }),
      data: args.body == null ? undefined : args.body,
      success: (res) => {
        const data = res.data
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
      fail: (err) => reject(new Error((err && err.errMsg) || "网络错误"))
    })
  })
}

function buildUrl(baseUrl, path, query) {
  const cleanPath = path.startsWith("/") ? path : `/${path}`
  const queryString = buildQueryString(query)
  return `${baseUrl}${cleanPath}${queryString ? `?${queryString}` : ""}`
}

function buildQueryString(query) {
  if (!query) return ""
  const parts = []
  Object.entries(query).forEach(([k, v]) => {
    if (String(v ?? "") === "") return
    parts.push(`${encodeURIComponent(k)}=${encodeURIComponent(String(v))}`)
  })
  return parts.join("&")
}

function uploadImage(path, filePath) {
  const url = getBaseUrl() + (path.startsWith("/") ? path : `/${path}`)
  return new Promise((resolve, reject) => {
    wx.uploadFile({
      url,
      filePath,
      name: "file",
      header: buildHeaders(),
      success: (res) => {
        try {
          const data = JSON.parse(res.data)
          if (data.code !== 0) {
            reject(new Error(data.message || "上传失败"))
            return
          }
          resolve(data.data)
        } catch {
          reject(new Error("上传返回格式不正确"))
        }
      },
      fail: (err) => reject(new Error((err && err.errMsg) || "上传失败"))
    })
  })
}

module.exports = {
  setAuthToken,
  clearAuth,
  apiGet,
  apiPost,
  apiPatch,
  apiDelete,
  uploadImage
}

