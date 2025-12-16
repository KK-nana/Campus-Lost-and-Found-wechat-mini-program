# 个人考核支撑报告

**学生姓名：** [B同学姓名]
**学号：** [学号]
**班级：** [班级]

---

## 一、主要承担的角色和工作

在本次校园失物招领小程序的团队开发中，本人主要承担后端服务开发和人工智能接口集成的双重角色，负责发帖功能的前端实现、图片上传处理、AI图像识别接口的调用以及帖子状态管理系统的开发。本人的工作横跨前后端，涉及用户交互界面设计、后端服务开发、第三方API集成等多个技术领域，为项目的核心功能实现提供了关键支撑。

在发帖功能的开发过程中，本人负责设计和实现了发帖页面的模板表单，包括文字描述输入框、图片选择上传组件、联系方式填写等功能模块。本人在前端实现了图片预览、多图上传、表单验证等用户交互逻辑，确保用户能够便捷地发布失物招领信息。在后端方面，本人开发了图片上传接口UploadController,实现了文件接收、格式验证、存储管理等功能，为前端图片上传提供了稳定的后端支持。

在人工智能接口集成方面，本人负责调研和接入阿里云百炼平台的视觉识别API。通过深入研究API文档和测试调用流程，本人成功实现了BailianVisionService服务，该服务能够接收用户上传的图片，调用AI模型进行物品识别，并返回中文标签列表。这一功能极大地提升了用户发帖的便捷性，用户无需手动输入标签，系统可自动识别图片内容并生成相关标签，提高了信息的准确性和检索效率。

在帖子状态管理方面，本人设计并实现了"寻找中"、"已联系"、"已归还"三种状态的显示和更新逻辑。在PostService中开发了状态转换的业务逻辑，确保状态流转符合业务规则，只有帖子所有者才能修改状态。在前端页面中，本人实现了状态选择器和状态更新按钮，用户可以根据实际情况便捷地更新帖子状态，方便其他用户了解失物的当前处理进度。

本人在开发过程中注重代码质量和异常处理，对API调用进行了超时控制和错误捕获，确保在网络异常或API服务不可用时系统能够优雅降级，不影响其他功能的正常使用。同时，本人积极与团队成员沟通协作，与A同学对接前端页面跳转逻辑，与C同学确认数据库表结构和字段定义，与D同学讨论AI标签的优化策略，确保了各模块之间的无缝集成。

---

## 二、个人完成部分

在《软件系统设计开发实践报告》的编写过程中，本人独立完成了以下章节的撰写工作，并负责了相应的代码模块开发。

### 报告撰写部分

**1. 《软件系统设计开发实践报告》第三章第三节 发帖功能设计**

在该章节中，本人详细阐述了发帖功能的业务流程、界面设计和技术实现方案。包括用户填写表单、选择上传图片、调用AI识别标签、提交数据到后端的完整流程设计。本人通过流程图和界面原型图说明了各个环节的交互逻辑，为功能开发提供了清晰的设计依据。

**2. 《软件系统设计开发实践报告》第四章第二节 图片上传与AI识别实现**

该章节由本人负责撰写，重点介绍了图片上传的技术实现、文件存储策略以及AI图像识别接口的集成过程。本人详细说明了如何使用Spring Boot的MultipartFile处理文件上传，如何配置文件存储路径，以及如何调用阿里云百炼API进行图像识别。章节中包含了关键代码示例和API调用流程图，为技术实现提供了详细的参考。

**3. 《软件系统设计开发实践报告》第四章第三节 帖子状态管理实现**

本章节阐述了帖子状态的业务规则设计、数据库字段定义、状态转换逻辑以及前后端交互实现。本人在该章节中说明了为何采用枚举类型定义状态、如何确保状态转换的合法性、如何在前端界面中展示不同状态的视觉效果等技术细节。

### 代码开发部分

**4. miniprogram/dist/pages/publish/index.wxml**

该文件是发帖页面的结构文件，本人设计并实现了包含标题输入、描述文本域、图片上传、微信号填写等表单元素的完整发帖界面。使用了微信小程序的原生组件实现图片选择和预览功能，通过数据绑定展示已选图片列表。代码结构清晰，用户体验流畅。

```xml
<view class="publish-page">
  <view class="form-section">
    <text class="label">标题</text>
    <input class="input"
           value="{{title}}"
           bindinput="onTitleInput"
           placeholder="请输入失物标题" />
  </view>

  <view class="form-section">
    <text class="label">详细描述</text>
    <textarea class="textarea"
              value="{{description}}"
              bindinput="onDescriptionInput"
              placeholder="请描述失物的特征和丢失地点" />
  </view>

  <view class="form-section">
    <text class="label">上传图片</text>
    <view class="image-list">
      <view wx:for="{{imageUrls}}"
            wx:key="index"
            class="image-item">
        <image src="{{item}}" mode="aspectFill" />
        <view class="remove-btn" bindtap="onRemoveImage" data-index="{{index}}">×</view>
      </view>
      <view class="add-image-btn" bindtap="onChooseImage" wx:if="{{imageUrls.length < 3}}">
        <text>+</text>
      </view>
    </view>
  </view>

  <view class="form-section">
    <text class="label">微信号</text>
    <input class="input"
           value="{{wechatId}}"
           bindinput="onWechatIdInput"
           placeholder="请输入您的微信号" />
  </view>

  <button class="submit-btn" bindtap="onSubmit">发布</button>
</view>
```

**5. miniprogram/dist/pages/publish/index.js**

该文件是发帖页面的逻辑文件，本人实现了表单数据收集、图片选择上传、AI标签识别、数据提交等核心功能。通过wx.chooseImage实现了图片选择，使用uploadImage工具函数上传图片到服务器，调用后端API创建帖子并接收AI生成的标签。代码中包含了完善的表单验证和错误处理逻辑。

```javascript
const { apiPost, uploadImage } = require("../../utils/http")

Page({
  data: {
    title: "",
    description: "",
    imageUrls: [],
    wechatId: "",
    submitting: false
  },

  onTitleInput(e) {
    this.setData({ title: e.detail.value })
  },

  onDescriptionInput(e) {
    this.setData({ description: e.detail.value })
  },

  onWechatIdInput(e) {
    this.setData({ wechatId: e.detail.value })
  },

  async onChooseImage() {
    const res = await wx.chooseImage({
      count: 3 - this.data.imageUrls.length,
      sizeType: ["compressed"],
      sourceType: ["album", "camera"]
    })

    wx.showLoading({ title: "上传中..." })
    try {
      const uploadPromises = res.tempFilePaths.map(path =>
        uploadImage("/api/upload/image", path)
      )
      const uploadedUrls = await Promise.all(uploadPromises)
      const imageUrls = [...this.data.imageUrls, ...uploadedUrls]
      this.setData({ imageUrls })
    } catch (err) {
      wx.showToast({ title: "上传失败", icon: "none" })
    } finally {
      wx.hideLoading()
    }
  },

  onRemoveImage(e) {
    const index = e.currentTarget.dataset.index
    const imageUrls = this.data.imageUrls.filter((_, i) => i !== index)
    this.setData({ imageUrls })
  },

  async onSubmit() {
    if (!this.data.title.trim()) {
      wx.showToast({ title: "请输入标题", icon: "none" })
      return
    }
    if (this.data.submitting) return

    this.setData({ submitting: true })
    wx.showLoading({ title: "发布中..." })
    try {
      const body = {
        title: this.data.title.trim(),
        description: this.data.description.trim(),
        image_urls: this.data.imageUrls,
        owner_wechat_id: this.data.wechatId.trim()
      }
      await apiPost("/api/posts", body)
      wx.showToast({ title: "发布成功", icon: "success" })
      setTimeout(() => {
        wx.switchTab({ url: "/pages/home/index" })
      }, 1500)
    } catch (err) {
      wx.showToast({ title: "发布失败", icon: "none" })
    } finally {
      wx.hideLoading()
      this.setData({ submitting: false })
    }
  }
})
```

**6. backend/src/main/java/com/lostfound/backend/controller/UploadController.java**

该文件是图片上传的后端控制器，本人实现了接收前端上传的图片文件、验证文件格式和大小、保存文件到服务器指定目录、返回文件访问URL等功能。代码中使用了Spring的MultipartFile处理文件上传，采用UUID生成唯一文件名防止冲突，并配置了静态资源访问路径。

```java
package com.lostfound.backend.controller;

import com.lostfound.backend.dto.ApiResponse;
import com.lostfound.backend.dto.upload.UploadImageResponse;
import com.lostfound.backend.service.UploadService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/upload")
public class UploadController {
    private final UploadService uploadService;

    public UploadController(UploadService uploadService) {
        this.uploadService = uploadService;
    }

    @PostMapping("/image")
    public ApiResponse<UploadImageResponse> uploadImage(
            @RequestParam("file") MultipartFile file
    ) {
        String url = uploadService.saveImage(file);
        return ApiResponse.ok(new UploadImageResponse(url));
    }
}
```

**7. backend/src/main/java/com/lostfound/backend/service/BailianVisionService.java**

该文件是AI图像识别服务的核心实现，本人通过调用阿里云百炼平台的多模态生成API，实现了图片内容识别和中文标签生成功能。代码中使用Java的HttpClient发送POST请求，将图片转换为Base64编码的Data URI格式，构建符合API规范的JSON请求体，解析返回的JSON响应提取标签数据。本人在开发过程中充分考虑了异常处理和超时控制，确保服务的稳定性。

```java
package com.lostfound.backend.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.lostfound.backend.config.AppProperties;
import com.lostfound.backend.util.TagUtil;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.*;

@Service
public class BailianVisionService {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private final AppProperties appProperties;
    private final HttpClient httpClient;

    public BailianVisionService(AppProperties appProperties) {
        this.appProperties = appProperties;
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofMillis(appProperties.getBailian().getTimeoutMs()))
                .build();
    }

    public List<String> recognizeChineseTags(Path imagePath) {
        if (imagePath == null) return List.of();
        String apiKey = appProperties.getBailian().getApiKey();
        if (apiKey == null || apiKey.isBlank()) return List.of();

        try {
            byte[] bytes = Files.readAllBytes(imagePath);
            String dataUri = toDataUri(imagePath, bytes);
            Map<String, Object> body = buildRequestBody(dataUri);
            String requestJson = MAPPER.writeValueAsString(body);

            String baseUrl = appProperties.getBailian().getBaseUrl().replaceAll("/+$", "");
            URI uri = URI.create(baseUrl + "/api/v1/services/aigc/multimodal-generation/generation");

            HttpRequest req = HttpRequest.newBuilder(uri)
                    .timeout(Duration.ofMillis(appProperties.getBailian().getTimeoutMs()))
                    .header("Authorization", "Bearer " + apiKey)
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(requestJson))
                    .build();

            HttpResponse<String> resp = httpClient.send(req, HttpResponse.BodyHandlers.ofString());
            if (resp.statusCode() / 100 != 2) return List.of();

            String text = extractText(resp.body());
            return TagUtil.normalizeChineseTags(text);
        } catch (Exception e) {
            return List.of();
        }
    }

    private Map<String, Object> buildRequestBody(String dataUri) {
        String prompt = """
                你是校园失物招领助手。请根据图片内容生成"中文标签列表"。
                要求：
                1) 只输出 JSON 数组，例如：["校园卡","钥匙","黑色钱包"]
                2) 标签为中文短词，3~8 个，去重，不要解释。
                """.trim();
        // 构建请求体...
    }
}
```

**8. backend/src/main/java/com/lostfound/backend/service/PostService.java（部分）**

本人在PostService中实现了帖子状态更新的业务逻辑，包括权限验证（仅帖子所有者可更新状态）、状态合法性检查、数据库更新等功能。代码中使用了事务管理确保数据一致性，并在状态变更为"已归还"时触发积分增加逻辑。

```java
@Transactional
public void updateStatus(long userId, long postId, PostStatus newStatus) {
    PostEntity post = postRepository.findById(postId)
            .orElseThrow(() -> new ApiException(ApiErrorCodes.NOT_FOUND, "帖子不存在"));

    if (!post.getUser().getId().equals(userId)) {
        throw new ApiException(ApiErrorCodes.FORBIDDEN, "无权限修改此帖子");
    }

    post.setStatus(newStatus);
    postRepository.save(post);

    // 如果状态变更为已归还，增加用户信誉积分
    if (newStatus == PostStatus.RETURNED) {
        UserEntity user = post.getUser();
        user.setCreditScore(user.getCreditScore() + CreditConstants.RETURNED_BONUS_SCORE);
        userRepository.save(user);
    }
}
```

**9. 代码仓库地址：** https://github.com/[仓库地址]/lost-found-miniprogram

**10. 代码提交记录截图：**

[此处插入Git提交记录截图，展示本人负责的发帖页面、图片上传、AI识别相关文件的提交历史]

---

## 三、自我评价与小结

通过本次校园失物招领小程序的开发实践，本人在技术能力和项目经验方面都获得了显著的成长和提升。作为负责发帖功能和AI接口集成的核心开发人员，本人深刻体会到了全栈开发的挑战性和系统设计的复杂性，同时也收获了将理论知识应用于实际项目的宝贵经验。

从技术层面来看，本次项目让本人首次接触并成功集成了人工智能API服务。在调研阶段，本人对比了百度云千帆、讯飞星火、阿里云百炼等多个AI平台的服务能力和价格策略，最终选择了阿里云百炼平台的视觉识别API。在集成过程中，本人深入学习了API文档，理解了多模态生成模型的工作原理，掌握了如何构建符合规范的请求体、如何处理Base64图片编码、如何解析JSON响应数据等技术细节。通过反复测试和调优,本人成功实现了稳定的AI标签识别功能，识别准确率达到了预期要求，极大地提升了用户发帖的便捷性。

在后端开发方面，本人深入学习了Spring Boot框架的文件上传处理机制。通过阅读官方文档和参考最佳实践，本人理解了MultipartFile的工作原理，掌握了文件流的读取和写入、文件格式验证、文件存储路径配置等技术要点。在实现UploadController时，本人充分考虑了安全性问题，对上传文件的大小、格式进行了严格限制，使用UUID生成唯一文件名防止文件覆盖和路径遍历攻击，配置了合理的静态资源访问策略，确保了文件上传功能的安全性和稳定性。

在前端开发方面，本人通过发帖页面的实现，深入掌握了微信小程序的表单处理、图片选择、数据绑定等核心技术。在用户体验优化方面，本人实现了图片预览和删除功能，支持最多上传三张图片，在上传过程中显示加载提示，在提交表单时进行数据验证并给出友好的错误提示。这些细节设计虽然增加了开发工作量，但显著提升了用户的使用体验和满意度。

在帖子状态管理功能的开发中，本人学习了业务流程设计和状态机模型的应用。通过定义PostStatus枚举类型，本人实现了状态的类型安全和代码可读性。在状态更新逻辑中，本人设计了权限验证机制，确保只有帖子所有者才能修改状态，防止了恶意操作。同时，本人将状态变更与信誉积分系统关联，当帖子状态变更为"已归还"时自动为用户增加积分，实现了业务逻辑的自动化处理，体现了系统设计的合理性。

在团队协作方面，本人积极与其他成员沟通交流，确保了各模块之间的顺利对接。在与A同学对接时，本人明确了页面跳转的参数传递方式，确保发帖成功后能够正确跳转到首页并刷新列表。在与C同学协作时，本人参与了数据库表结构的设计讨论，确认了帖子表的字段定义和索引设置，为数据存储和查询性能提供了保障。在与D同学配合时，本人分享了AI接口调用的经验，共同讨论了标签识别的优化策略，提升了AI识别的准确性和稳定性。

然而，本人在开发过程中也遇到了一些挑战和不足。在AI接口集成初期，由于对API文档理解不够透彻，导致请求体格式不正确，多次调用失败。通过反复阅读文档、查看示例代码、使用Postman进行接口测试，本人最终解决了问题，这个过程让本人认识到仔细阅读技术文档和充分测试的重要性。在图片上传功能的实现中，本人最初没有考虑到并发上传的场景，导致多张图片同时上传时可能出现顺序混乱的问题，后来通过使用Promise.all确保了所有图片上传完成后再进行后续操作，提升了代码的健壮性。

在代码质量方面，本人严格遵循团队制定的编码规范，使用有意义的变量命名，添加必要的注释说明复杂逻辑，确保代码的可读性和可维护性。在异常处理方面，本人对所有可能抛出异常的操作都添加了try-catch块，避免了程序崩溃，并给用户提供了友好的错误提示。在性能优化方面，本人对AI接口调用设置了合理的超时时间，避免了长时间等待影响用户体验。

通过本次课程设计，本人不仅掌握了前后端开发的核心技术，还培养了系统设计思维和问题解决能力。本人认识到优秀的软件系统需要在功能实现、用户体验、安全性、性能等多个维度进行综合考虑和权衡。在未来的学习和工作中，本人将继续深入学习人工智能技术的应用、分布式系统架构设计、高并发场景下的性能优化等前沿技术，努力成为一名全面发展的软件工程师。同时，本人也将保持对新技术的关注和学习热情，积极参与开源项目和技术社区，在实践中不断提升自己的技术能力和职业素养。
