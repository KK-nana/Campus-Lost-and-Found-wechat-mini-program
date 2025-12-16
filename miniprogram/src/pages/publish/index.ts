import { apiPost, uploadImage } from "../../utils/http"
import { MAX_POST_IMAGES } from "../../constants/app"

Page({
  data: {
    content: "",
    images: [] as string[],
    maxImages: MAX_POST_IMAGES,
    submitting: false
  },

  onContentInput(e: WechatMiniprogram.Input) {
    this.setData({ content: e.detail.value })
  },

  async onChooseImages() {
    const remaining = MAX_POST_IMAGES - this.data.images.length
    try {
      const res = await wx.chooseMedia({
        count: remaining,
        mediaType: ["image"],
        sizeType: ["compressed"]
      })
      const paths = res.tempFiles.map((f: { tempFilePath: string }) => f.tempFilePath)
      this.setData({ images: [...this.data.images, ...paths] })
    } catch {
      return
    }
  },

  async onSubmit() {
    if (!this.data.content.trim()) {
      wx.showToast({ title: "请填写内容", icon: "none" })
      return
    }
    this.setData({ submitting: true })
    try {
      const imageUrls: string[] = []
      for (const path of this.data.images) {
        const uploaded = await uploadImage("/api/uploads/images", path)
        imageUrls.push(uploaded.url)
      }
      await apiPost("/api/posts", { content: this.data.content, image_urls: imageUrls })
      wx.showToast({ title: "发布成功", icon: "success" })
      this.setData({ content: "", images: [] })
      wx.switchTab({ url: "/pages/home/index" })
    } catch (e) {
      wx.showToast({ title: (e as Error).message || "发布失败", icon: "none" })
    } finally {
      this.setData({ submitting: false })
    }
  }
})
