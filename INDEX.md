# PsyNote 智能课堂笔记系统

<div align="center">

![Java](https://img.shields.io/badge/Java-17-blue.svg)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.6-brightgreen.svg)
![MySQL](https://img.shields.io/badge/MySQL-8.0-orange.svg)
![MyBatis](https://img.shields.io/badge/MyBatis-4.0.1-red.svg)
![License](https://img.shields.io/badge/License-MIT-yellow.svg)

**基于RAG技术的智能课堂笔记系统**

[快速开始](QUICK_START.md) • [API文档](API_TEST.md) • [开发指南](DEVELOPMENT_GUIDE.md) • [项目结构](PROJECT_STRUCTURE.md)

</div>

---

## 📖 项目简介

PsyNote 是一个智能化的课堂笔记管理系统，结合了 RAG（检索增强生成）技术，帮助学生：

- 📚 **管理课程笔记**: 按课程组织知识库
- 📄 **智能文件解析**: 自动解析PDF、Word等格式
- 🤖 **AI智能问答**: 基于笔记内容回答问题
- 📝 **自动出题**: 根据知识点生成练习题
- 📊 **知识图谱**: 可视化知识结构关系
- 💾 **历史记录**: 保存问答历史和收藏

---

## ✨ 核心功能

### 1️⃣ 用户认证模块
- 用户注册与登录
- JWT Token认证
- 密码MD5加密

### 2️⃣ 课程管理模块
- 创建/编辑/删除课程
- 课程列表查询
- 课程详情查看

### 3️⃣ 知识库管理模块
- 为课程创建知识库
- 上传学习资料（PDF、Word等）
- 文件解析与向量化
- 知识库文件管理

### 4️⃣ RAG智能问答模块
- 基于知识库的智能问答
- 答案来源追溯
- 流式响应（SSE）
- 问答历史保存

### 5️⃣ 自动出题模块
- 根据知识点生成试题
- 支持多种题型（选择、判断、简答）
- 题目详情与解析

### 6️⃣ 历史与收藏模块
- 问答历史记录
- 收藏重要内容
- 分类管理收藏

### 7️⃣ 加分功能（待实现）
- 知识图谱生成与可视化
- 协作知识库共享
- 多模态检索（图片、语音）

---

## 🛠️ 技术栈

### 后端技术
- **框架**: Spring Boot 4.0.6
- **数据库**: MySQL 8.0+
- **ORM**: MyBatis 4.0.1
- **认证**: JWT (jjwt 0.11.5)
- **文档**: Swagger/OpenAPI 3.0
- **工具**: Lombok, Jackson

### 前端技术（待开发）
- 推荐使用: Vue.js 3 / React
- UI组件: Element Plus / Ant Design
- HTTP客户端: Axios

### 未来集成
- **向量数据库**: Milvus / Chroma / Pinecone
- **LLM API**: OpenAI GPT / 文心一言 / 通义千问
- **文件解析**: Apache PDFBox, Apache POI
- **知识图谱**: Neo4j（已有依赖）
- **缓存**: Redis

---

## 📁 项目结构

```
PsyNote/
├── src/main/java/com/psynote/psynote/
│   ├── common/           # 通用类（Result、ResultCode）
│   ├── config/           # 配置类（CORS、JWT、Swagger）
│   ├── controller/       # RESTful API控制器
│   ├── dto/              # 数据传输对象
│   ├── entity/           # 实体类
│   ├── exception/        # 异常处理
│   ├── mapper/           # MyBatis Mapper
│   ├── service/          # 业务逻辑层
│   └── util/             # 工具类
├── src/main/resources/
│   ├── application.properties  # 应用配置
│   └── db/init.sql            # 数据库初始化脚本
├── README.md             # 项目说明
├── QUICK_START.md        # 快速启动指南
├── API_TEST.md           # API测试示例
├── DEVELOPMENT_GUIDE.md  # 开发规范
└── pom.xml               # Maven配置
```

详细结构请查看: [PROJECT_STRUCTURE.md](PROJECT_STRUCTURE.md)

---

## 🚀 快速开始

### 前置要求
- JDK 17+
- Maven 3.6+
- MySQL 8.0+

### 5分钟启动

#### 1. 克隆项目
```bash
git clone <repository-url>
cd PsyNote
```

#### 2. 初始化数据库
```bash
mysql -u root -p < src/main/resources/db/init.sql
```

#### 3. 修改配置
编辑 `src/main/resources/application.properties`:
```properties
spring.datasource.username=你的用户名
spring.datasource.password=你的密码
```

#### 4. 编译运行
```bash
mvn clean install
mvn spring-boot:run
```

#### 5. 访问应用
- API地址: http://localhost:8080
- Swagger文档: http://localhost:8080/swagger-ui.html

详细步骤请查看: [QUICK_START.md](QUICK_START.md)

---

## 📡 API接口

### 基础信息
- **基础路径**: `/api/v1`
- **数据格式**: JSON
- **认证方式**: Bearer Token

### 主要接口

| 模块 | 接口 | 方法 | 说明 |
|------|------|------|------|
| 用户 | `/user/login` | POST | 用户登录 |
| 用户 | `/user/register` | POST | 用户注册 |
| 课程 | `/course/create` | POST | 创建课程 |
| 课程 | `/course/list` | GET | 获取课程列表 |
| 知识库 | `/knowledge/create` | POST | 创建知识库 |
| 知识库 | `/knowledge/upload` | POST | 上传文件 |
| 问答 | `/qa/ask` | POST | 智能问答 |
| 考试 | `/exam/generate` | POST | 生成试题 |
| 收藏 | `/collect/add` | POST | 添加收藏 |

完整API文档请查看: [API_TEST.md](API_TEST.md) 或访问 Swagger UI

---

## 📊 系统架构

```
┌─────────────────────────────────────────┐
│         客户端 (Frontend/Mobile)         │
└──────────────┬──────────────────────────┘
               │ HTTP/HTTPS
               ↓
┌──────────────────────────────────────────┐
│      JWT Authentication Filter           │
│      (Token验证与解析)                     │
└──────────────┬───────────────────────────┘
               │
               ↓
┌──────────────────────────────────────────┐
│         Controller Layer                  │
│      (RESTful API 入口)                   │
└──────────────┬───────────────────────────┘
               │
               ↓
┌──────────────────────────────────────────┐
│         Service Layer                     │
│      (业务逻辑处理)                        │
└──────────────┬───────────────────────────┘
               │
               ↓
┌──────────────────────────────────────────┐
│         Mapper Layer                      │
│      (MyBatis 数据访问)                   │
└──────────────┬───────────────────────────┘
               │
               ↓
┌──────────────────────────────────────────┐
│         MySQL Database                    │
│      (数据存储)                            │
└──────────────────────────────────────────┘
```

---

## 🗄️ 数据库设计

### 核心表结构

1. **user** - 用户表
2. **course** - 课程表
3. **knowledge_base** - 知识库表
4. **file** - 文件表
5. **qa_record** - 问答记录表
6. **exam_question** - 试题表
7. **collect** - 收藏表

详细设计请查看: `src/main/resources/db/init.sql`

---

## 🔧 开发指南

### 添加新功能

1. 创建Entity实体类
2. 定义Mapper接口
3. 编写Service业务逻辑
4. 创建Controller接口
5. 添加DTO对象
6. 更新数据库脚本
7. 编写Swagger文档

### 代码规范
- 遵循RESTful API设计
- 使用统一响应格式Result
- 添加完整的注释文档
- 遵循分层架构原则

详细规范请查看: [DEVELOPMENT_GUIDE.md](DEVELOPMENT_GUIDE.md)

---

## 📝 文档索引

| 文档 | 说明 |
|------|------|
| [README.md](README.md) | 项目主文档 |
| [QUICK_START.md](QUICK_START.md) | 5分钟快速启动指南 |
| [API_TEST.md](API_TEST.md) | API测试示例（curl命令） |
| [PROJECT_SUMMARY.md](PROJECT_SUMMARY.md) | 项目搭建总结 |
| [PROJECT_STRUCTURE.md](PROJECT_STRUCTURE.md) | 项目文件结构详解 |
| [DEVELOPMENT_GUIDE.md](DEVELOPMENT_GUIDE.md) | 开发规范与最佳实践 |
| [CHECKLIST.md](CHECKLIST.md) | 项目启动检查清单 |

---

## 🎯 待实现功能

以下功能框架已搭建，需要后续完善：

- [ ] **RAG检索增强**
  - 集成向量数据库
  - 接入LLM API
  - 实现语义检索

- [ ] **文件解析**
  - PDF文本提取
  - Word文档解析
  - 文本分块策略

- [ ] **向量化**
  - Embedding模型集成
  - 向量存储与检索

- [ ] **流式问答**
  - SSE实时推送
  - 打字机效果

- [ ] **知识图谱**
  - 实体关系抽取
  - Neo4j图谱存储
  - 可视化展示

- [ ] **协作功能**
  - 知识库共享
  - 邀请机制
  - 权限管理

- [ ] **多模态**
  - 图片OCR识别
  - 语音转文字
  - 多模态检索

---

## 🤝 贡献指南

欢迎提交Issue和Pull Request！

1. Fork 本仓库
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'feat: add some feature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 开启 Pull Request

---

## 📄 许可证

本项目采用 MIT 许可证 - 查看 [LICENSE](LICENSE) 文件了解详情

---

## 📞 联系方式

- 项目主页: [GitHub Repository](your-repo-url)
- 问题反馈: [Issues](your-issues-url)
- 邮箱: support@psynote.com

---

## 🙏 致谢

感谢以下开源项目：
- [Spring Boot](https://spring.io/projects/spring-boot)
- [MyBatis](https://mybatis.org/)
- [MySQL](https://www.mysql.com/)
- [Swagger](https://swagger.io/)

---

<div align="center">

**⭐ 如果这个项目对你有帮助，请给一个Star！**

Made with ❤️ by PsyNote Team

</div>
