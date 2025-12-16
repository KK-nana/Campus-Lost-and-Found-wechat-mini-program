const { apiDelete, apiGet, apiPatch, apiPost } = require("../../utils/http")
const { getNextStatusOptions } = require("../../utils/status")
const { toAbsoluteUrl } = require("../../utils/url")

Page({
  data: {
    id: 0,
    post: null,
    nextStatusOptions: [],
    pickedNextStatus: "",
    pickedNextStatusLabel: "请选择",
    // 评论相关
    comments: [],
    commentTotal: 0,
    newComment: "",
    submittingComment: false
  },

  async onLoad(query) {
    const id = Number((query && query.id) || 0)
    this.setData({ id })
    await this.loadPost()
    await this.loadComments()
  },

  async loadPost() {
    const post = await apiGet(`/api/posts/${this.data.id}`, {})
    post.image_urls = (post.image_urls || []).map(toAbsoluteUrl)
    const nextStatusOptions = getNextStatusOptions(post.status)
    this.setData({
      post,
      nextStatusOptions,
      pickedNextStatus: "",
      pickedNextStatusLabel: "请选择"
    })
  },

  async loadComments() {
    try {
      const res = await apiGet(`/api/posts/${this.data.id}/comments`, {})
      this.setData({
        comments: res.items || [],
        commentTotal: res.total || 0
      })
    } catch (err) {
      console.error("加载评论失败", err)
    }
  },

  onCommentInput(e) {
    this.setData({ newComment: e.detail.value })
  },

  async onSubmitComment() {
    const content = (this.data.newComment || "").trim()
    if (!content) {
      wx.showToast({ title: "请输入评论内容", icon: "none" })
      return
    }
    if (this.data.submittingComment) return

    this.setData({ submittingComment: true })
    try {
      await apiPost(`/api/posts/${this.data.id}/comments`, { content })
      wx.showToast({ title: "评论成功", icon: "success" })
      this.setData({ newComment: "" })
      await this.loadComments()
    } catch (err) {
      wx.showToast({ title: "评论失败", icon: "none" })
    } finally {
      this.setData({ submittingComment: false })
    }
  },

  async onDeleteComment(e) {
    const commentId = e.currentTarget.dataset.id
    if (!commentId) return

    const res = await wx.showModal({ title: "确认删除", content: "确定删除这条评论吗？" })
    if (!res.confirm) return

    try {
      await apiDelete(`/api/posts/${this.data.id}/comments/${commentId}`)
      wx.showToast({ title: "已删除", icon: "success" })
      await this.loadComments()
    } catch (err) {
      wx.showToast({ title: "删除失败", icon: "none" })
    }
  },

  onCopyWechat() {
    const wechatId = (this.data.post && this.data.post.owner_wechat_id) || ""
    if (!wechatId) return
    wx.setClipboardData({ data: wechatId })
  },

  onPickNextStatus(e) {
    const index = Number(e.detail.value)
    const option = this.data.nextStatusOptions[index]
    if (!option) return
    this.setData({ pickedNextStatus: option.value, pickedNextStatusLabel: option.label })
  },

  async onUpdateStatus() {
    if (!this.data.pickedNextStatus) return
    await apiPatch(`/api/posts/${this.data.id}/status`, { status: this.data.pickedNextStatus })
    wx.showToast({ title: "已更新", icon: "success" })
    await this.loadPost()
  },

  async onDelete() {
    const res = await wx.showModal({ title: "确认删除", content: "删除后无法恢复，确定继续吗？" })
    if (!res.confirm) return
    await apiDelete(`/api/posts/${this.data.id}`)
    wx.showToast({ title: "已删除", icon: "success" })
    wx.switchTab({ url: "/pages/home/index" })
  }
})
