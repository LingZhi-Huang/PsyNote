# PsyNote 项目文件结构

## 📁 完整目录结构

```
PsyNote/
│
├── .idea/                          # IDEA配置
├── .mvn/                           # Maven包装器
│
├── src/
│   ├── main/
│   │   ├── java/com/psynote/psynote/
│   │   │   │
│   │   │   ├── PsyNoteApplication.java          # 启动类
│   │   │   │
│   │   │   ├── common/                           # 通用模块
│   │   │   │   ├── Result.java                   # 统一响应格式
│   │   │   │   └── ResultCode.java               # 响应码枚举
│   │   │   │
│   │   │   ├── config/                           # 配置类
│   │   │   │   ├── CorsConfig.java               # CORS跨域配置
│   │   │   │   ├── JwtAuthenticationFilter.java  # JWT认证过滤器
│   │   │   │   └── SwaggerConfig.java            # Swagger配置
│   │   │   │
│   │   │   ├── controller/                       # 控制器层
│   │   │   │   ├── UserController.java           # 用户认证接口
│   │   │   │   ├── CourseController.java         # 课程管理接口
│   │   │   │   ├── KnowledgeBaseController.java  # 知识库管理接口
│   │   │   │   ├── QaController.java             # 智能问答接口
│   │   │   │   ├── ExamController.java           # 自动出题接口
│   │   │   │   └── HistoryController.java        # 历史收藏接口
│   │   │   │
│   │   │   ├── dto/                              # 数据传输对象
│   │   │   │   ├── request/                      # 请求DTO
│   │   │   │   │   ├── LoginRequest.java
│   │   │   │   │   ├── RegisterRequest.java
│   │   │   │   │   ├── CourseCreateRequest.java
│   │   │   │   │   ├── KbCreateRequest.java
│   │   │   │   │   ├── QaRequest.java
│   │   │   │   │   └── ExamGenerateRequest.java
│   │   │   │   │
│   │   │   │   └── response/                     # 响应DTO
│   │   │   │       ├── LoginResponse.java
│   │   │   │       └── QaResponse.java
│   │   │   │
│   │   │   ├── entity/                           # 实体类
│   │   │   │   ├── User.java                     # 用户实体
│   │   │   │   ├── Course.java                   # 课程实体
│   │   │   │   ├── KnowledgeBase.java            # 知识库实体
│   │   │   │   ├── FileEntity.java               # 文件实体
│   │   │   │   ├── QaRecord.java                 # 问答记录实体
│   │   │   │   ├── ExamQuestion.java             # 试题实体
│   │   │   │   └── Collect.java                  # 收藏实体
│   │   │   │
│   │   │   ├── exception/                        # 异常处理
│   │   │   │   ├── BusinessException.java        # 业务异常
│   │   │   │   └── GlobalExceptionHandler.java   # 全局异常处理器
│   │   │   │
│   │   │   ├── mapper/                           # MyBatis Mapper
│   │   │   │   ├── UserMapper.java
│   │   │   │   ├── CourseMapper.java
│   │   │   │   ├── KnowledgeBaseMapper.java
│   │   │   │   ├── FileMapper.java
│   │   │   │   ├── QaRecordMapper.java
│   │   │   │   ├── ExamQuestionMapper.java
│   │   │   │   └── CollectMapper.java
│   │   │   │
│   │   │   ├── service/                          # 服务层接口
│   │   │   │   ├── UserService.java
│   │   │   │   ├── CourseService.java
│   │   │   │   ├── KnowledgeBaseService.java
│   │   │   │   ├── QaService.java
│   │   │   │   ├── ExamService.java
│   │   │   │   ├── HistoryService.java
│   │   │   │   │
│   │   │   │   └── impl/                         # 服务层实现
│   │   │   │       ├── UserServiceImpl.java
│   │   │   │       ├── CourseServiceImpl.java
│   │   │   │       ├── KnowledgeBaseServiceImpl.java
│   │   │   │       ├── QaServiceImpl.java
│   │   │   │       ├── ExamServiceImpl.java
│   │   │   │       └── HistoryServiceImpl.java
│   │   │   │
│   │   │   └── util/                             # 工具类
│   │   │       ├── JwtUtil.java                  # JWT工具
│   │   │       ├── Md5Util.java                  # MD5加密
│   │   │       └── IdGenerator.java              # ID生成器
│   │   │
│   │   └── resources/
│   │       ├── application.properties            # 应用配置
│   │       ├── db/
│   │       │   └── init.sql                      # 数据库初始化脚本
│   │       ├── static/                           # 静态资源
│   │       └── templates/                        # 模板文件
│   │
│   └── test/
│       └── java/com/psynote/psynote/
│           └── PsyNoteApplicationTests.java      # 测试类
│
├── target/                           # 编译输出目录（git忽略）
├── uploads/                          # 文件上传目录（git忽略）
│
├── pom.xml                           # Maven配置文件
├── .gitignore                        # Git忽略配置
│
├── README.md                         # 项目说明文档
├── QUICK_START.md                    # 快速启动指南
├── API_TEST.md                       # API测试示例
├── PROJECT_SUMMARY.md                # 项目总结文档
└── DEVELOPMENT_GUIDE.md              # 开发规范文档
```

## 📊 文件统计

### Java文件
- **Controller**: 6个
- **Service接口**: 6个
- **Service实现**: 6个
- **Mapper**: 7个
- **Entity**: 7个
- **DTO**: 8个
- **Config**: 3个
- **Util**: 3个
- **Common**: 2个
- **Exception**: 2个
- **其他**: 1个（启动类）

**总计**: ~51个Java文件

### 配置文件
- `pom.xml`: Maven依赖配置
- `application.properties`: 应用配置
- `init.sql`: 数据库脚本
- `.gitignore`: Git忽略配置

### 文档文件
- `README.md`: 项目主文档
- `QUICK_START.md`: 快速启动指南
- `API_TEST.md`: API测试示例
- `PROJECT_SUMMARY.md`: 项目总结
- `DEVELOPMENT_GUIDE.md`: 开发规范

## 🎯 核心模块说明

### 1. common模块 (2个文件)
提供项目通用的基础类，所有模块都会使用。

### 2. config模块 (3个文件)
配置Spring Boot的各种功能，如安全、跨域、文档等。

### 3. controller模块 (6个文件)
RESTful API入口，处理HTTP请求和响应。

### 4. dto模块 (8个文件)
数据传输对象，用于前后端数据交互，解耦Entity。

### 5. entity模块 (7个文件)
数据库表对应的实体类，与Mapper配合使用。

### 6. exception模块 (2个文件)
统一的异常处理机制，保证错误响应格式一致。

### 7. mapper模块 (7个文件)
MyBatis数据访问接口，定义SQL操作。

### 8. service模块 (12个文件)
业务逻辑层，包含接口和实现，是项目的核心。

### 9. util模块 (3个文件)
通用工具类，提供JWT、加密、ID生成等功能。

## 📈 代码量估算

| 模块 | 文件数 | 预估行数 |
|------|--------|----------|
| Controller | 6 | ~300 |
| Service | 12 | ~600 |
| Mapper | 7 | ~200 |
| Entity | 7 | ~150 |
| DTO | 8 | ~200 |
| Config | 3 | ~150 |
| Util | 3 | ~150 |
| Common | 2 | ~100 |
| Exception | 2 | ~80 |
| **总计** | **50** | **~1930** |

加上配置文件和文档，整个项目约 **2500+ 行代码**。

## 🔍 关键文件说明

### 启动类
- `PsyNoteApplication.java`: Spring Boot应用入口

### 核心配置
- `Result.java`: 统一响应格式，所有接口都使用
- `JwtAuthenticationFilter.java`: JWT认证，保护所有需要登录的接口
- `GlobalExceptionHandler.java`: 全局异常处理，统一错误响应

### 业务核心
- `UserServiceImpl.java`: 用户认证逻辑
- `KnowledgeBaseServiceImpl.java`: 文件上传和知识库管理
- `QaServiceImpl.java`: RAG问答逻辑（待完善）

### 数据访问
- 所有Mapper文件: 定义数据库操作SQL

### 工具类
- `JwtUtil.java`: Token生成和验证
- `Md5Util.java`: 密码加密
- `IdGenerator.java`: 唯一ID生成

## 🚀 扩展建议

### 添加新功能时
1. 在 `entity/` 创建实体类
2. 在 `mapper/` 创建Mapper接口
3. 在 `service/` 创建Service接口和实现
4. 在 `controller/` 创建Controller
5. 在 `dto/` 创建请求/响应对象
6. 更新 `init.sql` 添加表结构

### 示例：添加"笔记"功能
```
✅ entity/Note.java
✅ mapper/NoteMapper.java
✅ service/NoteService.java + impl/NoteServiceImpl.java
✅ controller/NoteController.java
✅ dto/request/NoteCreateRequest.java
✅ dto/response/NoteResponse.java
✅ 更新 init.sql 添加 note 表
```

## 📝 注意事项

1. **保持分层清晰**: Controller → Service → Mapper
2. **使用DTO**: 不要直接返回Entity
3. **统一响应**: 使用Result类包装所有响应
4. **异常处理**: 使用BusinessException抛出业务异常
5. **文档更新**: 新增接口时添加Swagger注解
6. **Git提交**: 遵循commit规范

---

这个结构清晰、模块化、易于维护和扩展！✨
