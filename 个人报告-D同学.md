# 个人考核支撑报告

**学生姓名：** [D同学姓名]
**学号：** [学号]
**班级：** [班级]

---

## 一、主要承担的角色和工作

在本次校园失物招领小程序的团队开发中，本人主要担任人工智能集成工程师和系统运维配置工程师的双重角色，负责AI图像识别功能的深度开发、信誉积分系统的逻辑设计与实现，以及整个系统的环境初始化和配置管理。本人的工作聚焦于系统的智能化特性和基础设施配置，为项目的核心竞争力和稳定运行提供了关键支撑。

在AI图像识别功能的开发中，本人深度参与了从技术选型、接口调试到服务封装的完整过程。在项目启动阶段，本人负责调研市场上主流的AI视觉识别服务，包括百度云千帆、讯飞星火、阿里云百炼等平台的能力、价格和易用性。经过充分的对比测试，本人选择了阿里云百炼平台的通义千问VL模型，该模型在物品识别准确率和中文标签生成能力方面表现优异，且提供了免费的调用额度，符合本项目的需求。

在AI服务的封装实现中，本人在BailianVisionService的基础上进行了优化和扩展，开发了AiTagService标签服务层，实现了图片识别结果的后处理、标签去重、标签规范化等功能。本人设计了Prompt工程策略，通过精心设计的提示词引导AI模型生成符合校园失物招领场景的标签，如"校园卡"、"钥匙"、"水杯"、"书包"等常见物品类别。通过多轮测试和提示词优化,本人将标签识别的准确率和实用性提升到了满意的水平。

在信誉积分系统的开发中，本人负责设计了完整的积分规则和头衔体系。本人创建了CreditConstants常量类定义积分规则，规定当用户发布的帖子状态变更为"已归还"时，用户获得10分信誉积分。本人还设计了TitleUtil工具类实现头衔分级逻辑，根据用户的累计信誉积分自动计算对应的头衔等级，如"新手"、"助人为乐"、"拾金不昧"、"校园之星"等称号，激励用户积极参与失物招领活动。

在系统环境配置方面，本人负责了application.yml配置文件的编写和维护，配置了数据库连接参数、JPA自动建表策略、文件上传限制、AI接口参数等关键配置项。本人确保了配置文件使用环境变量的方式管理敏感信息，如数据库密码、AI的API Key等，避免了硬编码带来的安全隐患。本人还配置了Hibernate的ddl-auto为update模式，实现了数据库表结构的自动创建和更新，简化了数据库初始化流程。

本人在开发过程中注重代码的可配置性和可维护性，将所有可能变化的参数都提取为配置项，通过AppProperties配置类统一管理。这种设计使得系统能够灵活适应不同的部署环境，无需修改代码即可调整配置参数，提升了系统的可移植性和可维护性。

---

## 二、个人完成部分

在《软件系统设计开发实践报告》的编写过程中，本人独立完成了以下章节的撰写工作，并负责了相应的代码模块开发。

### 报告撰写部分

**1. 《软件系统设计开发实践报告》第三章第五节 AI图像识别技术方案**

在该章节中，本人详细阐述了AI图像识别技术的选型过程、工作原理和集成方案。本人介绍了多模态生成模型的概念、阿里云百炼平台的服务能力、API调用流程、Prompt工程策略等内容。本人通过技术对比表格说明了选择百炼平台的理由，通过流程图展示了从图片上传到标签生成的完整流程，为AI功能的实现提供了详细的技术文档。

**2. 《软件系统设计开发实践报告》第三章第六节 信誉积分系统设计**

该章节由本人负责撰写，详细介绍了信誉积分系统的业务规则、积分计算逻辑、头衔分级标准等内容。本人阐述了设计积分系统的目的是激励用户归还失物、建立诚信社区氛围。本人通过公式和表格说明了积分的获得方式和头衔的划分标准，为系统的游戏化设计提供了理论依据。

**3. 《软件系统设计开发实践报告》第四章第六节 AI标签识别功能实现**

本章节重点介绍了AI标签识别功能的技术实现，包括图片数据的Base64编码、HTTP请求的构建、JSON响应的解析、标签数据的后处理等技术细节。本人在该章节中结合代码示例说明了如何使用Java HttpClient发送异步HTTP请求、如何使用Jackson解析JSON数据、如何实现超时控制和异常处理等技术要点。

**4. 《软件系统设计开发实践报告》第四章第七节 信誉积分系统实现**

本章节阐述了信誉积分系统的后端实现，包括积分常量的定义、头衔计算工具的实现、积分自动增加的触发逻辑等内容。本人详细说明了如何在帖子状态更新为"已归还"时自动为用户增加积分、如何在用户信息查询时实时计算用户头衔、如何在前端展示积分和头衔信息等技术细节。

**5. 《软件系统设计开发实践报告》第五章第一节 系统部署与配置**

本章节由本人负责撰写，详细介绍了系统的部署流程和环境配置。包括数据库的安装和初始化、后端服务的编译和运行、环境变量的配置、微信小程序的部署等内容。本人提供了详细的部署步骤和配置示例，为项目的上线运行提供了完整的操作指南。

### 代码开发部分

**6. backend/src/main/java/com/lostfound/backend/service/AiTagService.java**

该文件是AI标签服务类，本人在BailianVisionService的基础上封装了更高层的业务逻辑。该服务接收图片路径，调用底层的视觉识别服务，对返回的标签进行去重、规范化、数量限制等后处理，确保标签数据的质量和一致性。

```java
package com.lostfound.backend.service;

import org.springframework.stereotype.Service;
import java.nio.file.Path;
import java.util.List;

@Service
public class AiTagService {
    private final BailianVisionService bailianVisionService;

    public AiTagService(BailianVisionService bailianVisionService) {
        this.bailianVisionService = bailianVisionService;
    }

    public List<String> generateTags(Path imagePath) {
        if (imagePath == null) {
            return List.of();
        }

        List<String> tags = bailianVisionService.recognizeChineseTags(imagePath);

        // 限制标签数量为最多8个
        if (tags.size() > 8) {
            return tags.subList(0, 8);
        }

        return tags;
    }
}
```

**7. backend/src/main/java/com/lostfound/backend/constant/CreditConstants.java**

该文件是信誉积分常量类，本人定义了积分系统的核心规则。目前定义了归还物品成功后的奖励积分为10分。该常量类采用了final class和private constructor的设计模式，防止实例化和继承，确保常量定义的不可变性。

```java
package com.lostfound.backend.constant;

public final class CreditConstants {
    private CreditConstants() {
    }

    /**
     * 物品归还成功后奖励的信誉积分
     */
    public static final int RETURNED_BONUS_SCORE = 10;
}
```

**8. backend/src/main/java/com/lostfound/backend/constant/TitleConstants.java**

该文件是头衔常量类，本人定义了不同积分段对应的用户头衔。通过有序的数组存储头衔信息，每个元素包含所需积分和头衔名称。这种设计使得头衔系统易于扩展，只需修改常量定义即可调整头衔体系。

```java
package com.lostfound.backend.constant;

public final class TitleConstants {
    private TitleConstants() {
    }

    public static class TitleLevel {
        public final int requiredScore;
        public final String title;

        public TitleLevel(int requiredScore, String title) {
            this.requiredScore = requiredScore;
            this.title = title;
        }
    }

    /**
     * 头衔等级定义（按积分从高到低排序）
     */
    public static final TitleLevel[] TITLE_LEVELS = {
            new TitleLevel(100, "校园之星"),
            new TitleLevel(50, "拾金不昧"),
            new TitleLevel(20, "助人为乐"),
            new TitleLevel(0, "新手")
    };
}
```

**9. backend/src/main/java/com/lostfound/backend/util/TitleUtil.java**

该文件是头衔工具类，本人实现了根据用户积分计算对应头衔的算法。通过遍历头衔等级数组，找到用户积分满足的最高头衔等级。这是一个纯函数，输入积分值返回头衔字符串，便于在多个地方复用。

```java
package com.lostfound.backend.util;

import com.lostfound.backend.constant.TitleConstants;

public final class TitleUtil {
    private TitleUtil() {
    }

    /**
     * 根据信誉积分计算用户头衔
     */
    public static String getTitleByScore(int creditScore) {
        for (TitleConstants.TitleLevel level : TitleConstants.TITLE_LEVELS) {
            if (creditScore >= level.requiredScore) {
                return level.title;
            }
        }
        return "新手";
    }
}
```

**10. backend/src/main/java/com/lostfound/backend/util/TagUtil.java**

该文件是标签工具类，本人实现了中文标签的规范化处理逻辑。该工具类解析AI返回的文本，提取JSON数组格式的标签列表，去除空标签、去重、限制长度等处理，确保标签数据的质量。这是一个关键的数据处理模块，直接影响AI识别功能的实用性。

```java
package com.lostfound.backend.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class TagUtil {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private static final int MAX_TAG_LENGTH = 10;

    private TagUtil() {
    }

    /**
     * 从AI返回的文本中提取和规范化中文标签
     */
    public static List<String> normalizeChineseTags(String text) {
        if (text == null || text.isBlank()) {
            return List.of();
        }

        try {
            // 尝试直接解析为JSON数组
            List<String> parsed = MAPPER.readValue(text, new TypeReference<List<String>>() {});
            return normalizeTags(parsed);
        } catch (Exception e) {
            // 如果不是JSON格式，尝试提取中括号内的内容
            int start = text.indexOf('[');
            int end = text.lastIndexOf(']');
            if (start >= 0 && end > start) {
                String json = text.substring(start, end + 1);
                try {
                    List<String> parsed = MAPPER.readValue(json, new TypeReference<List<String>>() {});
                    return normalizeTags(parsed);
                } catch (Exception ex) {
                    return List.of();
                }
            }
            return List.of();
        }
    }

    private static List<String> normalizeTags(List<String> tags) {
        Set<String> uniqueTags = new LinkedHashSet<>();
        for (String tag : tags) {
            if (tag != null && !tag.isBlank() && tag.length() <= MAX_TAG_LENGTH) {
                uniqueTags.add(tag.trim());
            }
        }
        return new ArrayList<>(uniqueTags);
    }
}
```

**11. backend/src/main/resources/application.yml**

该文件是系统配置文件，本人编写了完整的配置项，涵盖服务端口、数据库连接、JPA配置、文件上传限制、AI接口参数等内容。配置文件使用了环境变量的方式管理敏感信息，提供了合理的默认值，确保了系统的可配置性和安全性。

```yaml
server:
  port: 8080

spring:
  jackson:
    property-naming-strategy: SNAKE_CASE
  servlet:
    multipart:
      max-file-size: 5MB
      max-request-size: 10MB
  datasource:
    url: jdbc:mysql://${DB_HOST:127.0.0.1}:${DB_PORT:3306}/${DB_NAME:lost_found}?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai
    username: ${DB_USER:root}
    password: ${DB_PASSWORD:}
  jpa:
    hibernate:
      ddl-auto: update
    open-in-view: false

app:
  upload:
    directory: ${UPLOAD_DIR:uploads}
  auth:
    header-name: ${AUTH_HEADER_NAME:x-auth-token}
  bailian:
    base-url: ${BAILIAN_BASE_URL:https://dashscope.aliyuncs.com}
    api-key: ${BAILIAN_API_KEY:sk-xxx}
    vl-model: ${BAILIAN_VL_MODEL:qwen-vl-plus}
    timeout-ms: ${BAILIAN_TIMEOUT_MS:20000}
```

**12. backend/src/main/java/com/lostfound/backend/config/AppProperties.java**

该文件是配置属性类，本人实现了将application.yml中的配置项映射为Java对象的功能。使用Spring Boot的@ConfigurationProperties注解实现了类型安全的配置管理，将上传、认证、百炼等配置项封装为嵌套的配置类，便于在代码中注入和使用。

```java
package com.lostfound.backend.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "app")
public class AppProperties {
    private Upload upload = new Upload();
    private Auth auth = new Auth();
    private Bailian bailian = new Bailian();

    public static class Upload {
        private String directory = "uploads";

        public String getDirectory() {
            return directory;
        }

        public void setDirectory(String directory) {
            this.directory = directory;
        }
    }

    public static class Auth {
        private String headerName = "x-auth-token";

        public String getHeaderName() {
            return headerName;
        }

        public void setHeaderName(String headerName) {
            this.headerName = headerName;
        }
    }

    public static class Bailian {
        private String baseUrl = "https://dashscope.aliyuncs.com";
        private String apiKey = "";
        private String vlModel = "qwen-vl-plus";
        private int timeoutMs = 20000;

        // Getters and Setters...
    }

    // Getters...
}
```

**13. 代码仓库地址：** https://github.com/[仓库地址]/lost-found-miniprogram

**14. 代码提交记录截图：**

[此处插入Git提交记录截图，展示本人负责的AI服务、积分系统、配置管理相关文件的提交历史]

---

## 三、自我评价与小结

通过本次校园失物招领小程序的开发实践，本人在人工智能应用、系统配置管理、工具类设计等方面获得了深刻的学习和成长。作为负责AI集成和系统配置的核心开发人员，本人深刻体会到了新兴技术在传统应用场景中的巨大潜力，以及系统级配置对项目稳定性和可维护性的重要作用。

从人工智能应用层面来看，本次项目让本人首次将AI技术实际应用于软件系统开发。在技术选型阶段，本人系统地调研了市场上主流的AI服务平台，深入学习了多模态生成模型、视觉识别、自然语言处理等前沿技术的基本原理和应用场景。通过对比不同平台的能力特点、价格策略、API易用性，本人最终选择了阿里云百炼平台的通义千问VL模型，该模型在物品识别准确率和中文语义理解能力方面表现优异，且提供了慷慨的免费额度，非常适合本项目的需求。

在AI服务的集成实现中，本人深入学习了Prompt工程技术。通过精心设计的提示词，本人引导AI模型理解校园失物招领的特定场景，生成符合业务需求的中文标签。在多轮测试和优化过程中，本人发现提示词的表述方式、示例格式、约束条件等因素都会显著影响AI的输出质量。通过不断调整提示词策略，明确要求AI只输出JSON数组格式、标签为中文短词、数量控制在3到8个等约束条件，本人最终实现了高质量的标签识别效果。这个过程让本人认识到，AI技术的应用不仅仅是调用API那么简单，更需要深入理解业务场景、精心设计交互策略、反复测试优化效果。

在数据处理方面，本人开发的TagUtil工具类实现了对AI返回结果的规范化处理。由于AI模型的输出具有一定的不确定性，可能包含额外的解释文字、格式不标准、包含空标签等问题，本人通过编写健壮的解析逻辑，能够从各种格式的文本中提取有效的标签数据。使用JSON解析库处理标准格式，使用字符串截取方法提取中括号内的内容，通过去重、长度限制、空值过滤等后处理确保数据质量。这种防御性编程的思想体现了对系统健壮性的重视，确保了即使AI服务返回异常结果也不会导致系统崩溃。

在信誉积分系统的设计中，本人学习了游戏化设计的基本理念。通过引入积分和头衔机制，本人为系统增加了激励和认可的元素，鼓励用户积极参与失物招领活动，营造诚信互助的社区氛围。在积分规则的设计上，本人采用了简单明确的奖励机制，当用户发布的帖子状态变更为"已归还"时自动获得10分积分，无需复杂的审核流程。在头衔体系的设计上，本人划分了"新手"、"助人为乐"、"拾金不昧"、"校园之星"等多个等级，用户可以通过持续帮助他人归还失物来提升头衔，获得成就感和荣誉感。

在系统配置管理方面，本人深入学习了Spring Boot的配置体系和最佳实践。通过编写详细的application.yml配置文件，本人将数据库连接、文件上传、AI接口等各项参数集中管理，避免了配置项分散在代码中导致的维护困难。通过使用环境变量的方式管理敏感信息，如数据库密码、AI的API Key等，本人确保了配置文件可以安全地提交到代码仓库，同时在不同的部署环境中通过设置环境变量来覆盖默认值，提升了系统的安全性和可移植性。

在配置属性的映射实现中，本人使用了Spring Boot的@ConfigurationProperties注解，将YAML配置自动映射为类型安全的Java对象。这种方式不仅避免了在代码中使用字符串键名读取配置值的错误风险，还提供了IDE的代码提示和类型检查支持，极大地提升了开发体验和代码质量。通过将配置项封装为嵌套的配置类，本人实现了配置的模块化管理，使得配置结构清晰、易于理解和维护。

在团队协作方面，本人积极与其他成员沟通交流，分享AI技术的应用经验和配置管理的最佳实践。在与B同学协作时，本人将AI服务的调用逻辑进行了合理分层，底层的BailianVisionService负责与API的直接交互，上层的AiTagService负责业务逻辑封装，使得代码结构清晰、职责明确。在与C同学配合时，本人确保了积分增加逻辑与帖子状态更新逻辑的无缝集成，当状态变更为"已归还"时自动触发积分奖励，实现了业务流程的自动化。

然而，本人在开发过程中也遇到了一些挑战和不足。在AI接口调用初期，由于对HTTP异步请求的超时控制理解不够深入，导致在网络不稳定时出现请求阻塞的问题。通过学习Java HttpClient的超时配置机制，设置合理的连接超时和请求超时参数，本人最终解决了这个问题，确保了系统在AI服务不可用时能够快速失败并优雅降级。在标签识别准确率优化过程中，本人最初的提示词设计过于简单，导致AI返回的标签过于宽泛或不够准确，通过反复测试和调整提示词的措辞、示例和约束条件，本人逐步提升了识别效果，这个过程让本人认识到AI应用开发需要大量的实验和迭代优化。

在配置管理方面，本人最初将API Key直接写在配置文件中，后来在代码审查时被团队成员指出了安全隐患，才认识到敏感信息不应该硬编码或提交到代码仓库。通过采用环境变量的方式管理敏感配置，编写详细的部署文档说明如何设置环境变量，本人解决了这个安全问题，同时也学习了软件开发中的安全意识和最佳实践。

在代码质量方面，本人严格遵循编码规范，使用final class和private constructor的模式定义工具类和常量类，防止被实例化和继承。在工具方法的实现中采用纯函数的设计思想，输入确定则输出确定，无副作用，便于测试和复用。在异常处理方面，对所有可能失败的操作都添加了try-catch块，返回合理的默认值或空列表，避免了程序崩溃影响用户体验。

通过本次课程设计，本人不仅掌握了人工智能应用的实践技能，还培养了系统配置管理和工程实践能力。本人认识到AI技术正在深刻改变软件开发的方式，将AI能力集成到传统应用中可以极大地提升用户体验和产品竞争力。同时，本人也认识到系统配置管理在项目开发和运维中的关键作用，合理的配置设计可以提升系统的灵活性、安全性和可维护性。在未来的学习和工作中，本人将继续深入学习人工智能技术的最新发展、大模型的应用范式、Prompt工程的高级技巧等前沿知识,同时也将关注DevOps、容器化部署、配置管理自动化等系统运维技术，努力成为一名具备AI应用能力和系统思维的全栈工程师。
