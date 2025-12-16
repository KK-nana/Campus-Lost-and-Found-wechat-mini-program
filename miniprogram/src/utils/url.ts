import { runtimeConfig } from "../config/runtime"

export function toAbsoluteUrl(url: string) {
  if (!url) return ""
  if (url.startsWith("http://") || url.startsWith("https://")) return url
  if (!url.startsWith("/")) return url
  const baseUrl = runtimeConfig.baseUrl
  if (!baseUrl) return url
  return baseUrl.replace(/\/+$/, "") + url
}

