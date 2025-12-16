const { apiGet } = require("../../utils/http")
const { buildStatusOptions } = require("../../utils/status")

Page({
  data: {
    keyword: "",
    posts: [],
    statusOptions: buildStatusOptions(),
    currentStatus: "ALL",
    currentStatusLabel: "全部"
  },

  async onLoad() {
    await this.loadPosts()
  },

  onShow() {
    void this.loadPosts()
  },

  onKeywordInput(e) {
    this.setData({ keyword: e.detail.value })
  },

  onStatusChange(e) {
    const index = Number(e.detail.value)
    const option = this.data.statusOptions[index] || this.data.statusOptions[0]
    this.setData({ currentStatus: option.value, currentStatusLabel: option.label })
    void this.loadPosts()
  },

  onSearch() {
    void this.loadPosts()
  },

  async loadPosts() {
    try {
      const res = await apiGet("/api/posts", {
        keyword: this.data.keyword,
        status: this.data.currentStatus === "ALL" ? "" : this.data.currentStatus
      })
      this.setData({ posts: res.items })
    } catch (e) {
      wx.showToast({ title: (e && e.message) || "加载失败", icon: "none" })
    }
  },

  onOpenDetail(e) {
    const id = e.currentTarget.dataset.id
    wx.navigateTo({ url: `/pages/post-detail/index?id=${id}` })
  }
})

