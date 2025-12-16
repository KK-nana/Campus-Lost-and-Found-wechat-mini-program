# 个人考核支撑报告

**学生姓名：** [C同学姓名]
**学号：** [学号]
**班级：** [班级]

---

## 一、主要承担的角色和工作

在本次校园失物招领小程序的团队开发中，本人主要担任后端架构师和数据库设计师的角色，负责整个系统的数据模型设计、数据库表结构创建、用户认证系统开发以及帖子管理模块的后端服务实现。本人的工作是项目的基础设施建设，为前端界面和业务逻辑提供了稳定可靠的数据支撑和服务接口。

在项目启动阶段，本人根据需求分析文档，设计了系统的数据库架构。本人创建了用户表和帖子表的实体类,定义了字段类型、约束条件、索引策略等关键要素。在用户表的设计中，本人包含了微信ID、昵称、信誉积分、认证令牌等字段，支持微信小程序的用户身份管理和积分系统的实现。在帖子表的设计中，本人定义了标题、描述、图片URL列表、标签、状态、所有者等字段，并建立了与用户表的外键关联，确保了数据的关联性和完整性。同时，本人还参与了评论表的设计，支持用户在帖子下进行交流互动。

在用户认证系统的开发中，本人实现了完整的注册、登录、信息获取功能。本人开发了AuthController控制器，提供了注册和登录的RESTful API接口。在AuthService服务层中，本人实现了用户身份验证、令牌生成、会话管理等核心逻辑。本人采用了基于Token的认证机制，用户登录成功后生成唯一的访问令牌，前端在后续请求中携带该令牌进行身份验证，确保了系统的安全性和用户信息的保护。

在帖子管理模块的开发中，本人实现了帖子的发布、查询、搜索、删除等完整的CRUD功能。本人开发了PostController控制器和PostService服务层，提供了创建帖子、获取帖子列表、搜索帖子、查看帖子详情、更新帖子状态、删除帖子等API接口。在实现过程中，本人充分考虑了权限控制，确保用户只能删除和修改自己发布的帖子，防止了恶意操作。同时，本人实现了基于关键词和状态的帖子搜索功能，支持用户快速找到所需信息。

本人在开发过程中严格遵循RESTful API设计规范，定义了统一的响应数据格式ApiResponse，包含状态码、消息、数据等字段，确保了前后端接口的标准化和一致性。本人还实现了全局异常处理器GlobalExceptionHandler，统一处理业务异常和系统异常，向前端返回友好的错误信息，提升了系统的健壮性和用户体验。

---

## 二、个人完成部分

在《软件系统设计开发实践报告》的编写过程中，本人独立完成了以下章节的撰写工作，并负责了相应的代码模块开发。

### 报告撰写部分

**1. 《软件系统设计开发实践报告》第三章第一节 数据库设计**

在该章节中，本人详细阐述了系统的数据库架构设计，包括E-R图的绘制、表结构的定义、字段类型的选择、约束条件的设置、索引策略的制定等内容。本人分别介绍了用户表、帖子表、评论表的设计思路和字段说明，并说明了表之间的关联关系和参照完整性约束。该章节为数据库的实现提供了完整的设计文档。

**2. 《软件系统设计开发实践报告》第三章第四节 后端API接口设计**

该章节由本人负责撰写，详细列举了系统提供的所有RESTful API接口，包括接口路径、请求方法、请求参数、响应格式、状态码说明等信息。本人按照功能模块对接口进行了分类，包括用户认证接口、帖子管理接口、评论管理接口、图片上传接口等。该章节为前端开发提供了详细的接口文档，确保了前后端协作的顺畅性。

**3. 《软件系统设计开发实践报告》第四章第四节 用户认证系统实现**

本章节重点介绍了用户认证系统的技术实现，包括基于Token的认证机制、用户注册流程、用户登录流程、身份验证拦截器的实现等内容。本人在该章节中结合代码示例说明了如何生成UUID作为用户令牌、如何在HTTP请求头中传递令牌、如何在拦截器中验证令牌有效性等技术细节。

**4. 《软件系统设计开发实践报告》第四章第五节 帖子管理功能实现**

本章节阐述了帖子管理模块的后端实现，包括帖子发布、列表查询、关键词搜索、详情获取、状态更新、帖子删除等功能的业务逻辑和技术实现。本人详细说明了如何使用Spring Data JPA进行数据持久化、如何构建动态查询条件、如何实现分页功能、如何处理关联查询等技术要点。

### 代码开发部分

**5. backend/src/main/java/com/lostfound/backend/entity/UserEntity.java**

该文件是用户实体类，本人定义了用户表的完整结构，包括主键ID、微信ID、昵称、信誉积分、认证令牌、创建时间、更新时间等字段。使用JPA注解配置了表名、字段属性、索引、唯一约束等数据库特性。代码中还包含了PreUpdate钩子方法，自动更新修改时间字段。

```java
package com.lostfound.backend.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "users", indexes = {
        @Index(name = "idx_users_wechat_id", columnList = "wechat_id", unique = true),
        @Index(name = "idx_users_token", columnList = "token", unique = true)
})
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "wechat_id", nullable = false, length = 50, unique = true)
    private String wechatId;

    @Column(name = "nickname", nullable = false, length = 50)
    private String nickname;

    @Column(name = "credit_score", nullable = false)
    private int creditScore = 0;

    @Column(name = "token", nullable = false, length = 80, unique = true)
    private String token;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt = Instant.now();

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt = Instant.now();

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = Instant.now();
    }

    // Getters and Setters...
}
```

**6. backend/src/main/java/com/lostfound/backend/entity/PostEntity.java**

该文件是帖子实体类，本人设计了帖子表的完整结构，包括标题、描述、图片URL列表、标签列表、状态、联系方式、用户关联等字段。使用ManyToOne注解建立了与用户表的多对一关联关系，使用自定义的JsonStringListConverter转换器实现了字符串列表的数据库存储。

```java
package com.lostfound.backend.entity;

import com.lostfound.backend.entity.enums.PostStatus;
import com.lostfound.backend.util.JsonStringListConverter;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.List;

@Entity
@Table(name = "posts", indexes = {
        @Index(name = "idx_posts_user_id", columnList = "user_id"),
        @Index(name = "idx_posts_status", columnList = "status"),
        @Index(name = "idx_posts_created_at", columnList = "created_at")
})
public class PostEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", nullable = false, length = 100)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Convert(converter = JsonStringListConverter.class)
    @Column(name = "image_urls", columnDefinition = "TEXT")
    private List<String> imageUrls;

    @Convert(converter = JsonStringListConverter.class)
    @Column(name = "tags", columnDefinition = "TEXT")
    private List<String> tags;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private PostStatus status = PostStatus.SEARCHING;

    @Column(name = "owner_wechat_id", length = 50)
    private String ownerWechatId;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt = Instant.now();

    // Getters and Setters...
}
```

**7. backend/src/main/java/com/lostfound/backend/repository/UserRepository.java**

该文件是用户数据访问接口，本人继承了Spring Data JPA的JpaRepository接口，定义了根据微信ID查询用户、根据令牌查询用户等自定义查询方法。这些方法支持用户注册时的重复性检查和用户登录时的身份验证。

```java
package com.lostfound.backend.repository;

import com.lostfound.backend.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByWechatId(String wechatId);
    Optional<UserEntity> findByToken(String token);
}
```

**8. backend/src/main/java/com/lostfound/backend/repository/PostRepository.java**

该文件是帖子数据访问接口，本人定义了根据用户ID查询帖子列表、按创建时间降序排列等查询方法。这些方法支持个人中心页面展示用户发布的帖子列表，以及首页按时间顺序展示最新帖子。

```java
package com.lostfound.backend.repository;

import com.lostfound.backend.entity.PostEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PostRepository extends JpaRepository<PostEntity, Long> {
    List<PostEntity> findByUserIdOrderByCreatedAtDesc(long userId);
}
```

**9. backend/src/main/java/com/lostfound/backend/controller/AuthController.java**

该文件是用户认证控制器，本人实现了注册和登录两个核心接口。注册接口接收微信ID和昵称，检查用户是否已存在，创建新用户并生成认证令牌。登录接口接收微信ID，验证用户身份并返回令牌。代码中使用了DTO模式分离请求参数和响应数据，确保了接口的清晰性。

```java
package com.lostfound.backend.controller;

import com.lostfound.backend.dto.ApiResponse;
import com.lostfound.backend.dto.auth.AuthLoginRequest;
import com.lostfound.backend.dto.auth.AuthRegisterRequest;
import com.lostfound.backend.dto.auth.AuthTokenResponse;
import com.lostfound.backend.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ApiResponse<AuthTokenResponse> register(@Valid @RequestBody AuthRegisterRequest req) {
        String token = authService.register(req);
        return ApiResponse.ok(new AuthTokenResponse(token));
    }

    @PostMapping("/login")
    public ApiResponse<AuthTokenResponse> login(@Valid @RequestBody AuthLoginRequest req) {
        String token = authService.login(req);
        return ApiResponse.ok(new AuthTokenResponse(token));
    }
}
```

**10. backend/src/main/java/com/lostfound/backend/service/AuthService.java**

该文件是用户认证服务类，本人实现了注册、登录、身份验证等核心业务逻辑。在注册方法中检查微信ID是否已注册，创建用户实体并生成UUID令牌。在登录方法中验证微信ID是否存在，返回用户的认证令牌。代码中使用了Optional模式优雅处理空值情况，确保了代码的健壮性。

```java
package com.lostfound.backend.service;

import com.lostfound.backend.dto.auth.AuthLoginRequest;
import com.lostfound.backend.dto.auth.AuthRegisterRequest;
import com.lostfound.backend.entity.UserEntity;
import com.lostfound.backend.exception.ApiErrorCodes;
import com.lostfound.backend.exception.ApiException;
import com.lostfound.backend.repository.UserRepository;
import com.lostfound.backend.web.AuthContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
public class AuthService {
    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public String register(AuthRegisterRequest req) {
        Optional<UserEntity> existing = userRepository.findByWechatId(req.wechatId());
        if (existing.isPresent()) {
            throw new ApiException(ApiErrorCodes.ALREADY_EXISTS, "该微信ID已注册");
        }

        UserEntity user = new UserEntity();
        user.setWechatId(req.wechatId());
        user.setNickname(req.nickname());
        user.setToken(UUID.randomUUID().toString());
        userRepository.save(user);
        return user.getToken();
    }

    @Transactional(readOnly = true)
    public String login(AuthLoginRequest req) {
        UserEntity user = userRepository.findByWechatId(req.wechatId())
                .orElseThrow(() -> new ApiException(ApiErrorCodes.UNAUTHORIZED, "用户不存在"));
        return user.getToken();
    }

    public long requireCurrentUserId() {
        Long userId = AuthContext.getCurrentUserId();
        if (userId == null) {
            throw new ApiException(ApiErrorCodes.UNAUTHORIZED, "未登录");
        }
        return userId;
    }
}
```

**11. backend/src/main/java/com/lostfound/backend/controller/PostController.java**

该文件是帖子管理控制器，本人实现了帖子的完整CRUD接口。包括创建帖子、获取帖子列表（支持关键词和状态筛选）、获取帖子详情、更新帖子状态、删除帖子等功能。每个接口都进行了权限验证和参数校验，确保了系统的安全性和数据的合法性。

```java
package com.lostfound.backend.controller;

import com.lostfound.backend.dto.ApiResponse;
import com.lostfound.backend.dto.post.*;
import com.lostfound.backend.entity.PostEntity;
import com.lostfound.backend.entity.enums.PostStatus;
import com.lostfound.backend.service.AuthService;
import com.lostfound.backend.service.PostService;
import com.lostfound.backend.util.TimeUtil;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {
    private final AuthService authService;
    private final PostService postService;

    public PostController(AuthService authService, PostService postService) {
        this.authService = authService;
        this.postService = postService;
    }

    @PostMapping
    public ApiResponse<PostDetailResponse> create(@Valid @RequestBody PostCreateRequest req) {
        long userId = authService.requireCurrentUserId();
        PostEntity post = postService.create(userId, req);
        return ApiResponse.ok(toDetailResponse(post));
    }

    @GetMapping
    public ApiResponse<PostListResponse> list(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String status
    ) {
        PostStatus statusEnum = parseStatus(status);
        List<PostEntity> posts = postService.list(keyword, statusEnum);
        List<PostListItemResponse> items = posts.stream()
                .map(this::toListItemResponse)
                .toList();
        return ApiResponse.ok(new PostListResponse(items, items.size()));
    }

    @GetMapping("/{id}")
    public ApiResponse<PostDetailResponse> getById(@PathVariable long id) {
        PostEntity post = postService.getById(id);
        return ApiResponse.ok(toDetailResponse(post));
    }

    @PatchMapping("/{id}/status")
    public ApiResponse<Void> updateStatus(
            @PathVariable long id,
            @Valid @RequestBody PostStatusUpdateRequest req
    ) {
        long userId = authService.requireCurrentUserId();
        postService.updateStatus(userId, id, req.status());
        return ApiResponse.ok(null);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable long id) {
        long userId = authService.requireCurrentUserId();
        postService.delete(userId, id);
        return ApiResponse.ok(null);
    }

    // 辅助方法...
}
```

**12. 代码仓库地址：** https://github.com/[仓库地址]/lost-found-miniprogram

**13. 代码提交记录截图：**

[此处插入Git提交记录截图，展示本人负责的实体类、数据访问层、认证系统、帖子管理相关文件的提交历史]

---

## 三、自我评价与小结

通过本次校园失物招领小程序的开发实践，本人在后端开发、数据库设计、系统架构等方面获得了全面而深入的锻炼和提升。作为项目的后端架构师，本人负责了系统的基础设施建设和核心业务逻辑实现，深刻体会到了后端开发在整个软件系统中的关键作用和责任重大。

从数据库设计层面来看，本次项目让本人将课堂学习的数据库理论知识充分应用于实际开发。在设计用户表和帖子表时，本人充分考虑了数据的范式化、字段类型的选择、索引的优化、关联关系的建立等多个方面。通过为微信ID和令牌字段创建唯一索引，本人确保了用户身份的唯一性和查询效率的提升。通过为帖子表的状态和创建时间字段创建索引，本人优化了列表查询和筛选操作的性能。在实体类中使用JPA注解配置数据库特性，本人实现了对象关系映射的自动化，极大地简化了数据持久化的开发工作。

在用户认证系统的开发中，本人深入学习了Web应用的安全机制。通过实现基于Token的认证方案，本人理解了无状态认证的工作原理和优势。在注册流程中生成UUID作为用户的唯一令牌，在登录验证后返回该令牌给前端，前端在后续请求的HTTP头中携带令牌，后端通过拦截器验证令牌的有效性并获取当前用户身份。这种机制不仅保证了系统的安全性，还使得服务端无需维护会话状态，提升了系统的可扩展性。在开发过程中，本人还学习了密码加密、防止SQL注入、XSS攻击等安全防护措施的重要性。

在帖子管理模块的开发中，本人深入掌握了Spring Boot框架的核心特性。通过使用Spring Data JPA，本人能够以面向对象的方式操作数据库，无需编写繁琐的SQL语句。在实现复杂查询时，本人学习了使用JPA的Criteria API构建动态查询条件，根据用户提供的关键词和状态参数灵活组合查询逻辑。在权限控制方面，本人确保了用户只能修改和删除自己发布的帖子，通过在业务层验证当前用户ID与帖子所有者ID的一致性，防止了越权操作。这些安全措施体现了后端开发对系统安全性的重视和责任。

在RESTful API设计方面，本人严格遵循了REST架构风格的设计原则。使用HTTP方法语义化地表达操作类型，GET用于查询、POST用于创建、PATCH用于部分更新、DELETE用于删除。在URL设计上采用资源导向的命名方式，如/api/posts表示帖子资源集合，/api/posts/{id}表示特定的帖子资源。在响应数据格式上统一使用ApiResponse包装器，包含状态码、消息、数据等字段，确保了前后端接口的一致性和可预测性。这种标准化的API设计使得前端开发人员能够快速理解和调用接口，提升了团队协作的效率。

在异常处理方面，本人实现了全局异常处理器，统一捕获和处理业务异常和系统异常。通过定义ApiException自定义异常类和ApiErrorCodes错误码常量，本人能够在业务逻辑中抛出语义明确的异常，并在全局处理器中将其转换为统一格式的错误响应返回给前端。这种机制不仅简化了异常处理的代码，还向用户提供了友好的错误提示信息，提升了系统的用户体验和可维护性。

在团队协作方面，本人积极与前端开发同学沟通接口需求，确保API设计能够满足前端的使用场景。在项目初期，本人与A同学和B同学进行了多次技术讨论，明确了接口的请求参数、响应格式、错误码定义等细节。在开发过程中遇到接口调整时，本人及时通知相关同学并更新接口文档，避免了因接口变更导致的集成问题。本人还与D同学协作，在帖子创建接口中集成了AI标签识别服务，实现了业务逻辑的自动化处理。

然而，本人在开发过程中也遇到了一些挑战和不足。在项目初期，由于对Spring Boot的自动配置机制理解不够深入，导致在配置数据库连接时遇到了一些问题。通过阅读官方文档和查看配置类的源码，本人最终理解了application.yml配置文件的各项参数含义，成功配置了数据源和JPA属性。在实现复杂查询时，本人最初试图使用简单的Repository方法，但发现无法满足动态查询的需求，后来学习了Criteria API和Specification接口，才实现了灵活的查询逻辑。这些经历让本人认识到深入学习框架原理和不断探索新技术的重要性。

在代码质量方面，本人严格遵循编码规范，使用有意义的类名、方法名和变量名，确保代码的可读性。在服务层方法中添加了事务注解，确保了数据操作的原子性和一致性。在DTO类中使用了Java 14引入的Record类型，简化了数据传输对象的定义。在验证逻辑中使用了Bean Validation注解，实现了声明式的参数校验。这些最佳实践不仅提升了代码质量，还体现了对现代Java开发技术的掌握。

通过本次课程设计，本人不仅掌握了后端开发的核心技术，还培养了系统设计思维和工程实践能力。本人认识到优秀的后端系统不仅要实现功能需求，还要考虑安全性、性能、可扩展性、可维护性等多个方面。数据库设计要合理规范，业务逻辑要清晰健壮，API接口要标准统一，异常处理要完善友好。在未来的学习和工作中，本人将继续深入学习分布式系统架构、微服务设计模式、高并发场景下的性能优化等高级主题，努力成为一名优秀的后端工程师。同时，本人也将保持对新技术的关注和学习热情，积极参与技术社区和开源项目，在实践中不断提升自己的技术能力和职业素养。
