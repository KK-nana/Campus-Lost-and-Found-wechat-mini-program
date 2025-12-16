import { apiGet } from "../../utils/http"
import { PostStatusFilterOption, buildStatusOptions } from "../../utils/status"

type PostListItem = {
  id: number
  content: string
  ai_tags: string[]
  status: string
  status_label: string
  created_at: string
}

Page({
  data: {
    keyword: "",
    posts: [] as PostListItem[],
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

  onKeywordInput(e: WechatMiniprogram.Input) {
    this.setData({ keyword: e.detail.value })
  },

  onStatusChange(e: WechatMiniprogram.PickerChange) {
    const index = Number(e.detail.value)
    const option = (this.data.statusOptions[index] as PostStatusFilterOption) || this.data.statusOptions[0]
    this.setData({ currentStatus: option.value, currentStatusLabel: option.label })
    void this.loadPosts()
  },

  onSearch() {
    void this.loadPosts()
  },

  async loadPosts() {
    try {
      const res = await apiGet<{ items: PostListItem[] }>("/api/posts", {
        keyword: this.data.keyword,
        status: this.data.currentStatus === "ALL" ? "" : this.data.currentStatus
      })
      this.setData({ posts: res.items })
    } catch (e) {
      wx.showToast({ title: (e as Error).message || "加载失败", icon: "none" })
    }
  },

  onOpenDetail(e: WechatMiniprogram.BaseEvent) {
    const id = (e.currentTarget.dataset as { id: number }).id
    wx.navigateTo({ url: `/pages/post-detail/index?id=${id}` })
  }
})
