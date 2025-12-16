import { apiGet, apiPost, clearAuth, setAuthToken } from "../../utils/http"

type Me = {
  wechat_id: string
  nickname: string
  credit_score: number
  title: string
}

Page({
  data: {
    authed: false,
    wechatId: "",
    nickname: "",
    me: null as Me | null
  },

  onShow() {
    const token = wx.getStorageSync("auth_token") as string
    if (token) {
      setAuthToken(token)
      this.setData({ authed: true })
      void this.loadMe()
    } else {
      this.setData({ authed: false, me: null })
    }
  },

  onWechatIdInput(e: WechatMiniprogram.Input) {
    this.setData({ wechatId: e.detail.value })
  },

  onNicknameInput(e: WechatMiniprogram.Input) {
    this.setData({ nickname: e.detail.value })
  },

  async onRegister() {
    if (!this.data.wechatId.trim()) {
      wx.showToast({ title: "请输入微信号", icon: "none" })
      return
    }
    const res = await apiPost<{ token: string }>("/api/auth/register", {
      wechat_id: this.data.wechatId,
      nickname: this.data.nickname || "同学"
    })
    wx.setStorageSync("auth_token", res.token)
    setAuthToken(res.token)
    this.setData({ authed: true })
    await this.loadMe()
  },

  async loadMe() {
    const me = await apiGet<Me>("/api/users/me", {})
    this.setData({ me })
  },

  onRefresh() {
    void this.loadMe()
  },

  onLogout() {
    wx.removeStorageSync("auth_token")
    clearAuth()
    this.setData({ authed: false, me: null, wechatId: "", nickname: "" })
  }
})

