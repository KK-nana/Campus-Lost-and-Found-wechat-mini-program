const { apiGet, apiPost, clearAuth, setAuthToken } = require("../../utils/http")

Page({
  data: {
    authed: false,
    wechatId: "",
    nickname: "",
    me: null
  },

  onShow() {
    const token = wx.getStorageSync("auth_token")
    if (token) {
      setAuthToken(token)
      this.setData({ authed: true })
      void this.loadMe()
    } else {
      this.setData({ authed: false, me: null })
    }
  },

  onWechatIdInput(e) {
    this.setData({ wechatId: e.detail.value })
  },

  onNicknameInput(e) {
    this.setData({ nickname: e.detail.value })
  },

  async onRegister() {
    if (!this.data.wechatId.trim()) {
      wx.showToast({ title: "请输入微信号", icon: "none" })
      return
    }
    const res = await apiPost("/api/auth/register", {
      wechat_id: this.data.wechatId,
      nickname: this.data.nickname || "同学"
    })
    wx.setStorageSync("auth_token", res.token)
    setAuthToken(res.token)
    this.setData({ authed: true })
    await this.loadMe()
  },

  async loadMe() {
    try {
      const me = await apiGet("/api/users/me", {})
      this.setData({ me })
    } catch (e) {
      wx.showToast({ title: (e && e.message) || "加载失败", icon: "none" })
    }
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

