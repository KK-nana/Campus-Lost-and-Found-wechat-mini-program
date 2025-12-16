# Git提交指令使用说明

本文档说明如何为六位同学分别创建Git提交记录，用于个人报告中的代码提交截图。

## 方式一：使用批处理脚本（推荐）

### Windows系统

1. 确保已安装Git
2. 打开命令提示符（cmd）或PowerShell
3. 进入项目目录：
   ```cmd
   cd c:\Users\lin\Desktop\课设\拍照识别
   ```
4. 执行批处理脚本：
   ```cmd
   git提交指令.bat
   ```

### Linux/Mac系统

1. 执行Shell脚本：
   ```bash
   chmod +x git提交指令.sh
   ./git提交指令.sh
   ```

## 方式二：手动执行（分步骤）

如果脚本执行失败，可以手动逐步执行以下命令：

### 步骤0：初始化仓库

```bash
cd c:\Users\lin\Desktop\课设\拍照识别
git init
git branch -M main
```

### 步骤1：C同学提交（数据库和后端基础）

```bash
git config user.name "C同学"
git config user.email "studentC@example.com"

git add backend/src/main/java/com/lostfound/backend/entity/
git add backend/src/main/java/com/lostfound/backend/repository/
git add backend/src/main/java/com/lostfound/backend/service/AuthService.java
git add backend/src/main/java/com/lostfound/backend/service/PostService.java
git add backend/src/main/java/com/lostfound/backend/service/CommentService.java
git add backend/src/main/java/com/lostfound/backend/controller/AuthController.java
git add backend/src/main/java/com/lostfound/backend/controller/PostController.java
git add backend/src/main/java/com/lostfound/backend/controller/CommentController.java
git add backend/src/main/java/com/lostfound/backend/dto/
git add backend/src/main/java/com/lostfound/backend/exception/
git add backend/src/main/java/com/lostfound/backend/web/

git commit -m "feat: 实现数据库设计和后端基础架构

- 创建用户、帖子、评论实体类
- 实现数据访问层接口
- 开发用户认证系统
- 实现帖子和评论管理功能

完成人：C同学"
```

### 步骤2：D同学提交（AI识别和积分系统）

```bash
git config user.name "D同学"
git config user.email "studentD@example.com"

git add backend/src/main/java/com/lostfound/backend/service/BailianVisionService.java
git add backend/src/main/java/com/lostfound/backend/service/AiTagService.java
git add backend/src/main/java/com/lostfound/backend/constant/
git add backend/src/main/java/com/lostfound/backend/util/TagUtil.java
git add backend/src/main/java/com/lostfound/backend/util/TitleUtil.java
git add backend/src/main/resources/application.yml
git add backend/src/main/java/com/lostfound/backend/config/
git add backend/pom.xml

git commit -m "feat: 集成AI图像识别和信誉积分系统

- 集成阿里云百炼AI模型
- 开发标签识别服务
- 设计信誉积分和头衔体系
- 配置系统环境参数

完成人：D同学"
```

### 步骤3：B同学提交（发帖和图片上传）

```bash
git config user.name "B同学"
git config user.email "studentB@example.com"

git add backend/src/main/java/com/lostfound/backend/service/UploadService.java
git add backend/src/main/java/com/lostfound/backend/controller/UploadController.java
git add miniprogram/dist/pages/publish/
git add miniprogram/dist/utils/

git commit -m "feat: 实现发帖功能和图片上传

- 开发图片上传服务
- 实现发帖页面UI
- 集成AI标签识别
- 封装HTTP请求工具

完成人：B同学"
```

### 步骤4：A同学提交（主页和导航）

```bash
git config user.name "A同学"
git config user.email "studentA@example.com"

git add miniprogram/dist/pages/home/
git add miniprogram/dist/pages/post-detail/
git add miniprogram/dist/pages/profile/
git add miniprogram/dist/app.js
git add miniprogram/dist/app.json
git add miniprogram/dist/config/
git add miniprogram/project.config.json

git commit -m "feat: 实现前端主页、导航和详情页

- 开发首页帖子列表
- 配置底部导航栏
- 实现详情页和评论功能
- 开发个人中心页面

完成人：A同学"
```

### 步骤5：E同学提交（UI设计）

```bash
git config user.name "E同学"
git config user.email "studentE@example.com"

git add miniprogram/dist/app.wxss
git add miniprogram/dist/pages/home/index.wxss
git add miniprogram/dist/pages/publish/index.wxss
git add miniprogram/dist/pages/post-detail/index.wxss
git add miniprogram/dist/pages/profile/index.wxss

git commit -m "feat: 实现UI/UX设计和视觉样式

- 定义淡蓝色商务风格
- 设计全局样式组件
- 实现各页面视觉效果
- 开发响应式布局

完成人：E同学"
```

### 步骤6：F同学提交（文档和测试）

```bash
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

git commit -m "docs: 完成项目文档和测试报告

- 编写系统设计开发报告
- 整合六位同学个人报告
- 记录测试用例和结果
- 统计缺陷和修复情况

完成人：F同学"
```

## 查看提交记录

执行完所有提交后，查看提交历史：

```bash
# 查看简洁的提交历史
git log --oneline

# 查看详细的提交历史
git log --stat

# 查看图形化提交历史
git log --oneline --graph --all

# 导出提交记录到文件
git log --pretty=format:"%h - %an, %ar : %s" > 提交记录.txt
```

## 生成提交截图

每位同学需要截图的内容：

1. **提交列表截图**
   ```bash
   git log --oneline --author="自己的名字"
   ```
   截图显示自己的提交记录

2. **提交详情截图**
   ```bash
   git show <commit-hash>
   ```
   截图显示自己提交的文件列表和变更

3. **文件提交统计**
   ```bash
   git log --author="自己的名字" --stat
   ```
   截图显示自己修改的文件和代码行数

## 推送到远程仓库（可选）

如果需要推送到GitHub等远程仓库：

```bash
# 添加远程仓库
git remote add origin https://github.com/your-username/lost-found-miniprogram.git

# 推送到远程
git push -u origin main
```

## 注意事项

1. **执行顺序**：必须按C→D→B→A→E→F的顺序执行，因为后面的提交依赖前面的文件
2. **用户信息**：每次提交前都要修改user.name和user.email
3. **文件路径**：确保所有文件路径正确，使用反斜杠`\`或正斜杠`/`
4. **提交信息**：保持提交信息的格式和完整性
5. **截图时机**：完成所有提交后再统一截图

## 常见问题

### Q: 执行脚本提示"未找到文件"？
A: 检查文件路径是否正确，确保在项目根目录执行

### Q: 提交后如何修改？
A: 使用 `git commit --amend` 修改最后一次提交，或 `git reset` 撤销提交

### Q: 如何删除所有提交重新开始？
A: 执行 `rm -rf .git` 删除Git仓库，然后重新初始化

### Q: 截图时提交记录太多怎么办？
A: 使用 `git log --oneline --author="姓名" -n 10` 只显示指定用户的最近10条记录
