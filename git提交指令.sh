#!/bin/bash

# 校园失物招领小程序 - Git提交脚本
# 为六位同学分别创建提交记录

# ============================================
# 初始化Git仓库
# ============================================

# 如果还没有初始化仓库，执行以下命令
git init
git branch -M main

# ============================================
# C同学提交 - 数据库设计和后端基础服务
# ============================================

echo "C同学：提交数据库设计和后端基础架构"

# 配置C同学的提交信息
git config user.name "C同学"
git config user.email "studentC@example.com"

# 添加后端实体类
git add backend/src/main/java/com/lostfound/backend/entity/UserEntity.java
git add backend/src/main/java/com/lostfound/backend/entity/PostEntity.java
git add backend/src/main/java/com/lostfound/backend/entity/CommentEntity.java
git add backend/src/main/java/com/lostfound/backend/entity/enums/PostStatus.java

# 添加数据访问层
git add backend/src/main/java/com/lostfound/backend/repository/UserRepository.java
git add backend/src/main/java/com/lostfound/backend/repository/PostRepository.java
git add backend/src/main/java/com/lostfound/backend/repository/CommentRepository.java

# 添加认证服务
git add backend/src/main/java/com/lostfound/backend/service/AuthService.java
git add backend/src/main/java/com/lostfound/backend/controller/AuthController.java
git add backend/src/main/java/com/lostfound/backend/dto/auth/*.java

# 添加帖子管理
git add backend/src/main/java/com/lostfound/backend/service/PostService.java
git add backend/src/main/java/com/lostfound/backend/controller/PostController.java
git add backend/src/main/java/com/lostfound/backend/dto/post/*.java

# 添加评论管理
git add backend/src/main/java/com/lostfound/backend/service/CommentService.java
git add backend/src/main/java/com/lostfound/backend/controller/CommentController.java
git add backend/src/main/java/com/lostfound/backend/dto/comment/*.java

# 添加用户服务
git add backend/src/main/java/com/lostfound/backend/service/UserService.java
git add backend/src/main/java/com/lostfound/backend/controller/UserController.java
git add backend/src/main/java/com/lostfound/backend/dto/user/*.java

# 添加公共类
git add backend/src/main/java/com/lostfound/backend/dto/ApiResponse.java
git add backend/src/main/java/com/lostfound/backend/exception/*.java
git add backend/src/main/java/com/lostfound/backend/web/*.java
git add backend/src/main/java/com/lostfound/backend/util/JsonStringListConverter.java

# 提交
git commit -m "feat: 实现数据库设计和后端基础架构

- 创建用户、帖子、评论实体类及枚举
- 实现JPA数据访问层接口
- 开发用户认证系统（注册、登录、身份验证）
- 实现帖子管理CRUD功能（发布、查询、搜索、更新、删除）
- 实现评论管理功能（发表、查询、删除、权限控制）
- 设计统一的API响应格式和异常处理机制
- 配置认证拦截器和请求上下文管理

完成人：C同学"

# ============================================
# D同学提交 - AI识别和积分系统
# ============================================

echo "D同学：提交AI图像识别和信誉积分系统"

# 配置D同学的提交信息
git config user.name "D同学"
git config user.email "studentD@example.com"

# 添加AI服务
git add backend/src/main/java/com/lostfound/backend/service/BailianVisionService.java
git add backend/src/main/java/com/lostfound/backend/service/AiTagService.java
git add backend/src/main/java/com/lostfound/backend/util/TagUtil.java

# 添加积分系统
git add backend/src/main/java/com/lostfound/backend/constant/CreditConstants.java
git add backend/src/main/java/com/lostfound/backend/constant/TitleConstants.java
git add backend/src/main/java/com/lostfound/backend/util/TitleUtil.java
git add backend/src/main/java/com/lostfound/backend/util/TimeUtil.java

# 添加配置文件
git add backend/src/main/resources/application.yml
git add backend/src/main/java/com/lostfound/backend/config/AppProperties.java
git add backend/src/main/java/com/lostfound/backend/config/WebMvcConfig.java

# 添加主程序
git add backend/src/main/java/com/lostfound/backend/BackendApplication.java
git add backend/pom.xml

# 提交
git commit -m "feat: 集成AI图像识别和信誉积分系统

- 集成阿里云百炼多模态AI模型实现图片识别
- 开发AI标签服务，自动生成中文物品标签
- 实现标签数据解析和规范化处理
- 设计信誉积分规则和头衔分级体系
- 实现积分自动计算和头衔动态显示
- 配置系统环境参数（数据库、文件上传、AI接口）
- 编写配置属性类实现类型安全的配置管理

完成人：D同学"

# ============================================
# B同学提交 - 发帖功能和图片上传
# ============================================

echo "B同学：提交发帖功能和图片上传"

# 配置B同学的提交信息
git config user.name "B同学"
git config user.email "studentB@example.com"

# 添加图片上传
git add backend/src/main/java/com/lostfound/backend/service/UploadService.java
git add backend/src/main/java/com/lostfound/backend/controller/UploadController.java
git add backend/src/main/java/com/lostfound/backend/dto/upload/*.java

# 添加发帖页面
git add miniprogram/dist/pages/publish/index.wxml
git add miniprogram/dist/pages/publish/index.js
git add miniprogram/dist/pages/publish/index.json

# 添加工具类
git add miniprogram/dist/utils/http.js
git add miniprogram/dist/utils/url.js
git add miniprogram/dist/utils/status.js
git add miniprogram/dist/utils/time.js

# 提交
git commit -m "feat: 实现发帖功能和图片上传

- 开发图片上传服务，支持文件验证和存储
- 实现发帖页面UI，包含表单和图片选择器
- 集成AI标签识别到发帖流程
- 实现帖子状态显示和更新逻辑
- 封装HTTP请求工具模块
- 实现URL路径转换和状态选项管理

完成人：B同学"

# ============================================
# A同学提交 - 前端主页和导航
# ============================================

echo "A同学：提交前端主页、导航和详情页"

# 配置A同学的提交信息
git config user.name "A同学"
git config user.email "studentA@example.com"

# 添加首页
git add miniprogram/dist/pages/home/index.wxml
git add miniprogram/dist/pages/home/index.js
git add miniprogram/dist/pages/home/index.json

# 添加详情页
git add miniprogram/dist/pages/post-detail/index.wxml
git add miniprogram/dist/pages/post-detail/index.js
git add miniprogram/dist/pages/post-detail/index.json

# 添加个人中心
git add miniprogram/dist/pages/profile/index.wxml
git add miniprogram/dist/pages/profile/index.js
git add miniprogram/dist/pages/profile/index.json

# 添加全局配置
git add miniprogram/dist/app.js
git add miniprogram/dist/app.json
git add miniprogram/dist/config/runtime.js

# 添加项目配置
git add miniprogram/project.config.json
git add miniprogram/package.json

# 提交
git commit -m "feat: 实现前端主页、导航和详情页

- 开发首页帖子列表展示功能
- 实现搜索框和状态筛选器
- 配置底部导航栏（首页、发帖、我的）
- 实现页面跳转和参数传递逻辑
- 开发帖子详情页，支持评论功能
- 实现个人中心页面，展示用户信息和统计
- 配置小程序全局文件和路由

完成人：A同学"

# ============================================
# E同学提交 - UI/UX设计和样式
# ============================================

echo "E同学：提交UI/UX设计和样式文件"

# 配置E同学的提交信息
git config user.name "E同学"
git config user.email "studentE@example.com"

# 添加全局样式
git add miniprogram/dist/app.wxss

# 添加各页面样式
git add miniprogram/dist/pages/home/index.wxss
git add miniprogram/dist/pages/publish/index.wxss
git add miniprogram/dist/pages/post-detail/index.wxss
git add miniprogram/dist/pages/profile/index.wxss

# 提交
git commit -m "feat: 实现UI/UX设计和视觉样式

- 定义淡蓝色商务风格设计规范
- 设计全局样式（卡片、按钮、状态标签）
- 实现首页界面（搜索栏、筛选器、帖子卡片）
- 设计发帖页表单样式（输入框、图片上传区）
- 开发详情页视觉效果（图片轮播、评论区）
- 设计个人中心界面（用户卡片、统计数据）
- 实现响应式布局和渐变动画效果

完成人：E同学"

# ============================================
# F同学提交 - 测试文档和项目报告
# ============================================

echo "F同学：提交测试文档和项目报告"

# 配置F同学的提交信息
git config user.name "F同学"
git config user.email "studentF@example.com"

# 添加项目文档
git add 软件系统设计开发实践报告.md
git add 个人报告-A同学.md
git add 个人报告-B同学.md
git add 个人报告-C同学.md
git add 个人报告-D同学.md
git add 个人报告-E同学.md
git add 个人报告-F同学.md

# 添加README
git add README.md

# 添加其他文档
git add .gitignore

# 提交
git commit -m "docs: 完成项目文档和测试报告

- 编写《软件系统设计开发实践报告》
- 整合六位同学的个人考核支撑报告
- 记录系统测试用例和测试结果
- 统计项目缺陷和修复情况
- 编写项目README文档
- 配置Git忽略规则

完成人：F同学"

# ============================================
# 完成提示
# ============================================

echo ""
echo "========================================"
echo "Git提交完成！"
echo "========================================"
echo ""
echo "查看提交历史："
echo "git log --oneline --graph --all"
echo ""
echo "查看详细提交信息："
echo "git log --stat"
echo ""
echo "导出提交记录："
echo "git log --pretty=format:'%h - %an, %ar : %s' > 提交记录.txt"
echo ""
