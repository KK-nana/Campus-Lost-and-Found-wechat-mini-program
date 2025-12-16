@echo off
chcp 65001 >nul
echo ========================================
echo 校园失物招领小程序 - Git提交脚本
echo ========================================
echo.

REM ============================================
REM 初始化Git仓库
REM ============================================

git init
git branch -M main

REM ============================================
REM C同学提交 - 数据库设计和后端基础服务
REM ============================================

echo C同学：提交数据库设计和后端基础架构
git config user.name "C同学"
git config user.email "studentC@example.com"

git add backend/src/main/java/com/lostfound/backend/entity/
git add backend/src/main/java/com/lostfound/backend/repository/
git add backend/src/main/java/com/lostfound/backend/service/AuthService.java
git add backend/src/main/java/com/lostfound/backend/service/PostService.java
git add backend/src/main/java/com/lostfound/backend/service/CommentService.java
git add backend/src/main/java/com/lostfound/backend/service/UserService.java
git add backend/src/main/java/com/lostfound/backend/controller/AuthController.java
git add backend/src/main/java/com/lostfound/backend/controller/PostController.java
git add backend/src/main/java/com/lostfound/backend/controller/CommentController.java
git add backend/src/main/java/com/lostfound/backend/controller/UserController.java
git add backend/src/main/java/com/lostfound/backend/dto/
git add backend/src/main/java/com/lostfound/backend/exception/
git add backend/src/main/java/com/lostfound/backend/web/
git add backend/src/main/java/com/lostfound/backend/util/JsonStringListConverter.java

git commit -m "feat: 实现数据库设计和后端基础架构" -m "" -m "- 创建用户、帖子、评论实体类及枚举" -m "- 实现JPA数据访问层接口" -m "- 开发用户认证系统（注册、登录、身份验证）" -m "- 实现帖子管理CRUD功能" -m "- 实现评论管理功能" -m "- 设计统一的API响应格式和异常处理机制" -m "" -m "完成人：C同学"

echo.

REM ============================================
REM D同学提交 - AI识别和积分系统
REM ============================================

echo D同学：提交AI图像识别和信誉积分系统
git config user.name "D同学"
git config user.email "studentD@example.com"

git add backend/src/main/java/com/lostfound/backend/service/BailianVisionService.java
git add backend/src/main/java/com/lostfound/backend/service/AiTagService.java
git add backend/src/main/java/com/lostfound/backend/constant/
git add backend/src/main/java/com/lostfound/backend/util/TagUtil.java
git add backend/src/main/java/com/lostfound/backend/util/TitleUtil.java
git add backend/src/main/java/com/lostfound/backend/util/TimeUtil.java
git add backend/src/main/resources/application.yml
git add backend/src/main/java/com/lostfound/backend/config/
git add backend/src/main/java/com/lostfound/backend/BackendApplication.java
git add backend/pom.xml

git commit -m "feat: 集成AI图像识别和信誉积分系统" -m "" -m "- 集成阿里云百炼多模态AI模型" -m "- 开发AI标签服务自动生成中文标签" -m "- 实现标签解析和规范化处理" -m "- 设计信誉积分规则和头衔体系" -m "- 配置系统环境参数" -m "" -m "完成人：D同学"

echo.

REM ============================================
REM B同学提交 - 发帖功能和图片上传
REM ============================================

echo B同学：提交发帖功能和图片上传
git config user.name "B同学"
git config user.email "studentB@example.com"

git add backend/src/main/java/com/lostfound/backend/service/UploadService.java
git add backend/src/main/java/com/lostfound/backend/controller/UploadController.java
git add miniprogram/dist/pages/publish/
git add miniprogram/dist/utils/

git commit -m "feat: 实现发帖功能和图片上传" -m "" -m "- 开发图片上传服务" -m "- 实现发帖页面UI和逻辑" -m "- 集成AI标签识别" -m "- 实现帖子状态管理" -m "- 封装HTTP请求工具" -m "" -m "完成人：B同学"

echo.

REM ============================================
REM A同学提交 - 前端主页和导航
REM ============================================

echo A同学：提交前端主页、导航和详情页
git config user.name "A同学"
git config user.email "studentA@example.com"

git add miniprogram/dist/pages/home/
git add miniprogram/dist/pages/post-detail/
git add miniprogram/dist/pages/profile/
git add miniprogram/dist/app.js
git add miniprogram/dist/app.json
git add miniprogram/dist/config/
git add miniprogram/project.config.json
git add miniprogram/package.json

git commit -m "feat: 实现前端主页、导航和详情页" -m "" -m "- 开发首页帖子列表和搜索" -m "- 配置底部导航栏" -m "- 实现页面跳转逻辑" -m "- 开发帖子详情页和评论功能" -m "- 实现个人中心页面" -m "" -m "完成人：A同学"

echo.

REM ============================================
REM E同学提交 - UI/UX设计和样式
REM ============================================

echo E同学：提交UI/UX设计和样式文件
git config user.name "E同学"
git config user.email "studentE@example.com"

git add miniprogram/dist/app.wxss
git add miniprogram/dist/pages/home/index.wxss
git add miniprogram/dist/pages/publish/index.wxss
git add miniprogram/dist/pages/post-detail/index.wxss
git add miniprogram/dist/pages/profile/index.wxss

git commit -m "feat: 实现UI/UX设计和视觉样式" -m "" -m "- 定义淡蓝色商务风格规范" -m "- 设计全局样式组件" -m "- 实现各页面视觉效果" -m "- 开发响应式布局" -m "" -m "完成人：E同学"

echo.

REM ============================================
REM F同学提交 - 测试文档和项目报告
REM ============================================

echo F同学：提交测试文档和项目报告
git config user.name "F同学"
git config user.email "studentF@example.com"

git add 软件系统设计开发实践报告.md
git add 个人报告-A同学.md
git add 个人报告-B同学.md
git add 个人报告-C同学.md
git add 个人报告-D同学.md
git add 个人报告-E同学.md
git add 个人报告-F同学.md
git add README.md
git add .gitignore

git commit -m "docs: 完成项目文档和测试报告" -m "" -m "- 编写软件系统设计开发实践报告" -m "- 整合六位同学个人报告" -m "- 记录系统测试用例和结果" -m "- 统计缺陷和修复情况" -m "" -m "完成人：F同学"

echo.
echo ========================================
echo Git提交完成！
echo ========================================
echo.
echo 查看提交历史：
echo git log --oneline --graph --all
echo.

pause
