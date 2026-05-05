# PsyNote 智能课堂笔记系统

<div align="center">

**基于RAG技术的智能课堂笔记系统 | Spring Boot + MyBatis + MySQL + JWT**

[快速开始](QUICK_START.md) • [API文档](API_TEST.md) • [开发指南](DEVELOPMENT_GUIDE.md) • [项目总览](INDEX.md)

</div>

---

## 📖 简介

PsyNote是一个智能化的课堂笔记管理系统，支持课程管理、知识库管理、智能问答、自动出题等功能。

### 核心功能
- ✅ 用户认证（JWT Token）
- ✅ 课程管理（CRUD）
- ✅ 知识库管理（文件上传、解析）
- ✅ RAG智能问答（待集成LLM）
- ✅ 自动出题（待集成LLM）
- ✅ 历史记录与收藏
- 🔄 知识图谱生成（规划中）
- 🔄 协作知识库（规划中）

---

## ⚙️ 技术栈

- **后端框架**: Spring Boot 4.0.6
- **数据库**: MySQL 8.0+
- **ORM框架**: MyBatis 4.0.1
- **认证方式**: JWT Token (jjwt 0.11.5)
- **API文档**: Swagger/OpenAPI 3.0
- **其他**: Lombok, Jackson

## 项目结构
```
src/main/java/com/psynote/psynote/
├── common/                    # 通用类
│   ├── Result.java           # 统一响应格式
│   └── ResultCode.java       # 响应码枚举
├── config/                    # 配置类
│   ├── CorsConfig.java       # CORS跨域配置
│   ├── JwtAuthenticationFilter.java  # JWT认证过滤器
│   └── SwaggerConfig.java    # Swagger配置
├── controller/                # 控制器层
│   ├── UserController.java   # 用户认证
│   ├── CourseController.java # 课程管理
│   ├── KnowledgeBaseController.java  # 知识库管理
│   ├── QaController.java     # 智能问答
│   ├── ExamController.java   # 自动出题
│   └── HistoryController.java  # 历史与收藏
├── dto/                       # 数据传输对象
│   ├── request/              # 请求DTO
│   └── response/             # 响应DTO
├── entity/                    # 实体类
│   ├── User.java
│   ├── Course.java
│   ├── KnowledgeBase.java
│   ├── FileEntity.java
│   ├── QaRecord.java
│   ├── ExamQuestion.java
│   └── Collect.java
├── exception/                 # 异常处理
│   ├── BusinessException.java
│   └── GlobalExceptionHandler.java
├── mapper/                    # MyBatis Mapper
│   ├── UserMapper.java
│   ├── CourseMapper.java
│   ├── KnowledgeBaseMapper.java
│   ├── FileMapper.java
│   ├── QaRecordMapper.java
│   ├── ExamQuestionMapper.java
│   └── CollectMapper.java
├── service/                   # 服务层接口
│   └── impl/                 # 服务层实现
├── util/                      # 工具类
│   ├── JwtUtil.java          # JWT工具
│   ├── Md5Util.java          # MD5加密
│   └── IdGenerator.java      # ID生成器
└── PsyNoteApplication.java   # 启动类
```

## 🚀 快速开始

### 环境要求
- JDK 17+
- Maven 3.6+
- MySQL 8.0+

### 5分钟启动

**Step 1**: 初始化数据库
```bash
mysql -u root -p < src/main/resources/db/init.sql
```

**Step 2**: 修改配置
编辑 `src/main/resources/application.properties`，设置MySQL用户名和密码

**Step 3**: 编译运行
```bash
mvn clean install
mvn spring-boot:run
```

**Step 4**: 访问应用
- API: http://localhost:8080
- Swagger: http://localhost:8080/swagger-ui.html

📝 **详细步骤**: [QUICK_START.md](QUICK_START.md)

---

## 📡 API接口

### 基础信息
- **路径**: `/api/v1`
- **格式**: JSON
- **认证**: Bearer Token

### 主要模块

| 模块 | 接口示例 | 说明 |
|------|---------|------|
| 用户 | `POST /user/login` | 登录注册 |
| 课程 | `GET /course/list` | 课程管理 |
| 知识库 | `POST /knowledge/upload` | 文件上传 |
| 问答 | `POST /qa/ask` | 智能问答 |
| 考试 | `POST /exam/generate` | 自动出题 |
| 收藏 | `POST /collect/add` | 收藏管理 |

📝 **完整API文档**: [API_TEST.md](API_TEST.md)

---

## 📁 项目结构

```
src/main/java/com/psynote/psynote/
├── common/           # 通用类
├── config/           # 配置类
├── controller/       # 控制器 (6个)
├── dto/              # 数据传输对象
├── entity/           # 实体类 (7个)
├── exception/        # 异常处理
├── mapper/           # MyBatis Mapper (7个)
├── service/          # 服务层 (6+6个)
└── util/             # 工具类
```

📝 **详细结构**: [PROJECT_STRUCTURE.md](PROJECT_STRUCTURE.md)

---

## 📚 文档导航

| 文档 | 说明 |
|------|------|
| [INDEX.md](INDEX.md) | 🏠 项目总览（从这里开始） |
| [QUICK_START.md](QUICK_START.md) | 🚀 5分钟快速启动指南 |
| [API_TEST.md](API_TEST.md) | 🧪 API测试示例 |
| [PROJECT_SUMMARY.md](PROJECT_SUMMARY.md) | 📋 项目搭建总结 |
| [PROJECT_STRUCTURE.md](PROJECT_STRUCTURE.md) | 📁 项目文件结构详解 |
| [DEVELOPMENT_GUIDE.md](DEVELOPMENT_GUIDE.md) | 📖 开发规范与最佳实践 |
| [CHECKLIST.md](CHECKLIST.md) | ✅ 启动检查清单 |

---

## 🎯 待实现功能

以下功能框架已搭建，需要后续完善：

1. **RAG检索增强** - 集成向量数据库和LLM
2. **文件解析与向量化** - PDF、Word等格式处理
3. **流式问答(SSE)** - 实时推送答案
4. **知识图谱** - Neo4j图谱生成
5. **协作知识库** - 共享与权限管理
6. **多模态检索** - 图片、语音识别

---

## 💡 开发建议

### 添加新接口
1. 在对应的 Controller 中添加方法
2. 在 Service 接口和实现类中添加业务逻辑
3. 如需访问数据库，在 Mapper 中添加SQL
4. 添加Swagger注解

### JWT认证
所有需要认证的接口都会在 `JwtAuthenticationFilter` 中验证Token。

### 文件上传
文件默认上传到项目根目录的 `uploads/` 文件夹。

---

## 📄 许可证

MIT License

---

<div align="center">

**⭐ 如果这个项目对你有帮助，请给一个Star！**

Made with ❤️ by PsyNote Team

</div>
