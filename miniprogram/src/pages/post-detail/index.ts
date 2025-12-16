import { apiDelete, apiGet, apiPatch, apiPost } from "../../utils/http"
import { getNextStatusOptions, PostStatusOption } from "../../utils/status"
import { toAbsoluteUrl } from "../../utils/url"

type PostDetail = {
  id: number
  content: string
  image_urls: string[]
  ai_tags: string[]
  status: string
  status_label: string
  created_at: string
  owner_wechat_id: string
  owner_nickname: string
  can_update_status: boolean
}

type Comment = {
  id: number
  content: string
  created_at: string
  user_id: number
  user_nickname: string
  can_delete: boolean
}

type CommentListResponse = {
  items: Comment[]
  total: number
}

Page({
  data: {
    id: 0,
    post: null as PostDetail | null,
    nextStatusOptions: [] as PostStatusOption[],
    pickedNextStatus: "" as string,
    pickedNextStatusLabel: "请选择",
    comments: [] as Comment[],
    commentTotal: 0,
    newComment: "",
    submittingComment: false
  },

  async onLoad(query: Record<string, string>) {
    const id = Number(query.id || 0)
    this.setData({ id })
    await Promise.all([this.loadPost(), this.loadComments()])
  },

  async loadPost() {
    const post = await apiGet<PostDetail>(`/api/posts/${this.data.id}`, {})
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
      const res = await apiGet<CommentListResponse>(`/api/posts/${this.data.id}/comments`, {})
      this.setData({
        comments: res.items || [],
        commentTotal: res.total || 0
      })
    } catch (e) {
      console.error("加载评论失败", e)
    }
  },

  onCopyWechat() {
    const wechatId = this.data.post?.owner_wechat_id || ""
    if (!wechatId) return
    wx.setClipboardData({ data: wechatId })
  },

  onPickNextStatus(e: WechatMiniprogram.PickerChange) {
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
  },

  onCommentInput(e: WechatMiniprogram.Input) {
    this.setData({ newComment: e.detail.value })
  },

  async onSubmitComment() {
    const content = this.data.newComment.trim()
    if (!content) {
      wx.showToast({ title: "请输入评论内容", icon: "none" })
      return
    }
    this.setData({ submittingComment: true })
    try {
      await apiPost(`/api/posts/${this.data.id}/comments`, { content })
      this.setData({ newComment: "" })
      wx.showToast({ title: "评论成功", icon: "success" })
      await this.loadComments()
    } catch (e) {
      wx.showToast({ title: (e as Error).message || "评论失败", icon: "none" })
    } finally {
      this.setData({ submittingComment: false })
    }
  },

  async onDeleteComment(e: WechatMiniprogram.BaseEvent) {
    const commentId = (e.currentTarget.dataset as { id: number }).id
    const res = await wx.showModal({ title: "确认删除", content: "确定删除这条评论吗？" })
    if (!res.confirm) return
    try {
      await apiDelete(`/api/posts/${this.data.id}/comments/${commentId}`)
      wx.showToast({ title: "已删除", icon: "success" })
      await this.loadComments()
    } catch (e) {
      wx.showToast({ title: (e as Error).message || "删除失败", icon: "none" })
    }
  }
})
