# PsyNote 项目启动检查清单

## ✅ 环境准备检查

### 必需软件
- [ ] JDK 17 或更高版本已安装
  ```bash
  java -version
  ```
  
- [ ] Maven 3.6+ 已安装
  ```bash
  mvn -version
  ```
  
- [ ] MySQL 8.0+ 已安装并运行
  ```bash
  mysql --version
  ```

- [ ] Git 已安装（可选）
  ```bash
  git --version
  ```

---

## ✅ 数据库配置检查

### 1. 创建数据库
```sql
-- 执行 init.sql 脚本
mysql -u root -p < src/main/resources/db/init.sql
```

### 2. 验证表是否创建成功
```sql
USE psynote;
SHOW TABLES;
```

应该看到以下8张表：
- [ ] user
- [ ] course
- [ ] knowledge_base
- [ ] file
- [ ] qa_record
- [ ] exam_question
- [ ] collect

### 3. 修改配置文件
编辑 `src/main/resources/application.properties`:

```properties
# 修改为你的MySQL用户名和密码
spring.datasource.username=root      # ← 检查
spring.datasource.password=root      # ← 检查
```

---

## ✅ 项目编译检查

### 1. 清理项目
```bash
mvn clean
```

### 2. 下载依赖
```bash
mvn dependency:resolve
```

### 3. 编译项目
```bash
mvn compile
```

### 4. 打包项目（可选）
```bash
mvn package -DskipTests
```

**预期结果**: 没有ERROR，BUILD SUCCESS

---

## ✅ 启动应用检查

### 方式1: 使用Maven启动
```bash
mvn spring-boot:run
```

### 方式2: 运行JAR包
```bash
java -jar target/PsyNote-0.0.1-SNAPSHOT.jar
```

### 方式3: IDE启动
在IDEA中右键点击 `PsyNoteApplication.java` → Run

**预期输出**:
```
Started PsyNoteApplication in X.XXX seconds
```

---

## ✅ 服务验证检查

### 1. 访问Swagger文档
打开浏览器: http://localhost:8080/swagger-ui.html

- [ ] 页面正常加载
- [ ] 能看到所有Controller
- [ ] 接口列表完整

### 2. 测试健康检查
```bash
curl http://localhost:8080/api/v1/user/login
```

**预期**: 返回参数错误（因为没有传参），说明服务正常

---

## ✅ API功能测试

### 测试1: 用户注册
```bash
curl -X POST http://localhost:8080/api/v1/user/register \
  -H "Content-Type: application/json" \
  -d '{"username":"test001","password":"e10adc3949ba59abbe56e057f20f883e","confirmPwd":"e10adc3949ba59abbe56e057f20f883e"}'
```

**预期**: `{"code":200,"msg":"操作成功","data":null}`

### 测试2: 用户登录
```bash
curl -X POST http://localhost:8080/api/v1/user/login \
  -H "Content-Type: application/json" \
  -d '{"username":"test001","password":"e10adc3949ba59abbe56e057f20f883e"}'
```

**预期**: 返回userId、username和token

保存返回的token，后续测试使用。

### 测试3: 创建课程
```bash
# 将 YOUR_TOKEN 替换为实际token
curl -X POST http://localhost:8080/api/v1/course/create \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -d '{"courseName":"计算机网络","courseCode":"CS301","teacher":"张老师"}'
```

**预期**: 返回courseId和createTime

### 测试4: 获取课程列表
```bash
curl -X GET http://localhost:8080/api/v1/course/list \
  -H "Authorization: Bearer YOUR_TOKEN"
```

**预期**: 返回课程列表数组

### 测试5: 未授权访问
```bash
# 不带Token访问需要认证的接口
curl -X GET http://localhost:8080/api/v1/course/list
```

**预期**: `{"code":401,"msg":"未登录 / Token 过期","data":null}`

---

## ✅ 数据库验证

### 检查数据是否插入
```sql
USE psynote;

-- 查看用户
SELECT * FROM user;

-- 查看课程
SELECT * FROM course;
```

**预期**: 能看到刚才创建的数据

---

## ✅ 日志检查

### 查看控制台输出
- [ ] 没有ERROR级别日志
- [ ] SQL语句正常打印（如果开启了MyBatis日志）
- [ ] 请求日志正常

### 日志文件（如果配置了）
```bash
# 查看日志目录
ls logs/
```

---

## ✅ 文件上传测试

### 创建上传目录
```bash
# Windows
mkdir uploads

# Linux/Mac
mkdir -p uploads
```

### 测试文件上传
```bash
curl -X POST http://localhost:8080/api/v1/knowledge/upload \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -F "courseId=c123" \
  -F "kbId=kb123" \
  -F "file=@test.pdf"
```

**预期**: 返回fileId和上传状态

---

## ✅ 性能检查

### 启动时间
- [ ] 应用在30秒内启动完成

### 响应时间
- [ ] 登录接口响应 < 500ms
- [ ] 查询接口响应 < 300ms

---

## ✅ 安全检查

### JWT认证
- [ ] 公开接口（登录、注册）无需Token
- [ ] 其他接口必须携带Token
- [ ] Token格式错误时返回401
- [ ] Token过期时返回401

### 密码安全
- [ ] 数据库中密码是MD5加密的
- [ ] 日志中不打印明文密码

### CORS配置
- [ ] 跨域请求正常（如果前端分离）

---

## ✅ 代码质量检查

### 编译警告
```bash
mvn clean compile
```
- [ ] 没有编译警告

### 代码规范
- [ ] 所有类有注释
- [ ] 方法有JavaDoc
- [ ] 命名符合规范

---

## ✅ 文档检查

### 文档完整性
- [ ] README.md 存在且内容完整
- [ ] QUICK_START.md 步骤清晰
- [ ] API_TEST.md 示例可用
- [ ] Swagger注解完整

### Swagger文档
访问 http://localhost:8080/swagger-ui.html
- [ ] 所有接口都有描述
- [ ] 请求参数说明清楚
- [ ] 响应示例正确

---

## ✅ 常见问题排查

### 问题1: 端口被占用
**症状**: `Port 8080 was already in use`

**解决**: 
```properties
# 修改 application.properties
server.port=8081
```

### 问题2: MySQL连接失败
**症状**: `Communications link failure`

**检查**:
- [ ] MySQL服务是否启动
- [ ] 用户名密码是否正确
- [ ] 数据库是否存在
- [ ] 防火墙是否阻止

### 问题3: 依赖下载失败
**症状**: `Could not resolve dependencies`

**解决**:
```bash
# 清理本地仓库
mvn dependency:purge-local-repository

# 重新下载
mvn clean install
```

### 问题4: JWT验证失败
**症状**: 所有接口返回401

**检查**:
- [ ] Token格式: `Bearer {token}` (有空格)
- [ ] Token是否复制完整
- [ ] Token是否过期

---

## ✅ 最终确认清单

### 基础功能
- [x] 项目能成功编译
- [x] 应用能成功启动
- [x] Swagger文档可访问
- [x] 用户注册功能正常
- [x] 用户登录功能正常
- [x] JWT认证正常工作
- [x] 课程CRUD功能正常
- [x] 数据库操作正常

### 高级功能（框架已搭建，待实现）
- [ ] RAG智能问答（需集成LLM）
- [ ] 文件解析与向量化
- [ ] 流式问答(SSE)
- [ ] 知识图谱生成
- [ ] 协作知识库

### 文档
- [x] README.md 完整
- [x] 快速启动指南可用
- [x] API测试示例完整
- [x] 开发规范文档齐全

---

## 🎉 启动成功标志

如果你完成了以上所有检查项，并且：

✅ 能看到Swagger页面  
✅ 能成功注册用户  
✅ 能成功登录并获取Token  
✅ 能使用Token访问受保护的接口  
✅ 能在数据库中看到插入的数据  

**恭喜你！PsyNote 项目已经成功启动！** 🎊

---

## 📝 下一步建议

1. **熟悉项目结构**: 阅读 PROJECT_STRUCTURE.md
2. **学习开发规范**: 阅读 DEVELOPMENT_GUIDE.md
3. **开始开发功能**: 参考 API_TEST.md 进行测试
4. **集成RAG**: 实现智能问答核心功能
5. **添加前端**: 开发用户界面

---

## 🆘 需要帮助？

- 查看项目总结: `PROJECT_SUMMARY.md`
- 查看开发规范: `DEVELOPMENT_GUIDE.md`
- 查看API文档: http://localhost:8080/swagger-ui.html

---

**检查日期**: _______________  
**检查人**: _______________  
**备注**: _______________
