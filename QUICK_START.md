# PsyNote 快速启动指南

## 🎯 5分钟快速启动

### 前置条件
确保已安装：
- ✅ JDK 17 或更高版本
- ✅ Maven 3.6+
- ✅ MySQL 8.0+

---

## 步骤 1: 初始化数据库

打开终端，执行以下命令：

```bash
# 登录MySQL
mysql -u root -p

# 在MySQL中执行
source C:\Users\Nayo\IdeaProjects\PsyNote\src\main\resources\db\init.sql

# 或者直接执行
mysql -u root -p < C:\Users\Nayo\IdeaProjects\PsyNote\src\main\resources\db\init.sql
```

---

## 步骤 2: 配置数据库连接

编辑文件：`src/main/resources/application.properties`

修改以下内容：
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/psynote?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
spring.datasource.username=root          # 改为你的MySQL用户名
spring.datasource.password=root          # 改为你的MySQL密码
```

---

## 步骤 3: 编译项目

在项目根目录打开终端：

```bash
cd C:\Users\Nayo\IdeaProjects\PsyNote

# 清理并编译
mvn clean install

# 如果跳过测试（更快）
mvn clean install -DskipTests
```

---

## 步骤 4: 启动应用

```bash
# 方式1: 使用Maven
mvn spring-boot:run

# 方式2: 运行jar包
java -jar target/PsyNote-0.0.1-SNAPSHOT.jar

# 方式3: 在IDEA中直接运行 PsyNoteApplication.java
```

看到以下输出表示启动成功：
```
Started PsyNoteApplication in X.XXX seconds
```

---

## 步骤 5: 验证启动

### 访问Swagger文档
打开浏览器访问：http://localhost:8080/swagger-ui.html

你应该能看到所有API接口的文档。

### 测试健康检查
```bash
curl http://localhost:8080/api/v1/user/login
```

---

## 步骤 6: 测试核心功能

### 1️⃣ 用户注册

```bash
curl -X POST http://localhost:8080/api/v1/user/register ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"test001\",\"password\":\"e10adc3949ba59abbe56e057f20f883e\",\"confirmPwd\":\"e10adc3949ba59abbe56e057f20f883e\"}"
```

> 密码是 "123456" 的MD5值

### 2️⃣ 用户登录

```bash
curl -X POST http://localhost:8080/api/v1/user/login ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"test001\",\"password\":\"e10adc3949ba59abbe56e057f20f883e\"}"
```

保存返回的 `token`，后续请求需要使用。

### 3️⃣ 创建课程

将 `YOUR_TOKEN` 替换为上一步获取的token：

```bash
curl -X POST http://localhost:8080/api/v1/course/create ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer YOUR_TOKEN" ^
  -d "{\"courseName\":\"计算机网络\",\"courseCode\":\"CS301\",\"teacher\":\"张老师\",\"description\":\"基础课程\"}"
```

### 4️⃣ 获取课程列表

```bash
curl -X GET http://localhost:8080/api/v1/course/list ^
  -H "Authorization: Bearer YOUR_TOKEN"
```

---

## 🐛 常见问题

### 问题1: 端口8080被占用

**解决方案**: 修改 `application.properties`
```properties
server.port=8081
```

### 问题2: MySQL连接失败

**检查清单**:
- [ ] MySQL服务是否启动？
- [ ] 用户名和密码是否正确？
- [ ] 数据库 `psynote` 是否已创建？
- [ ] 防火墙是否阻止连接？

### 问题3: 编译错误

**解决方案**:
```bash
# 清理Maven缓存
mvn clean

# 重新下载依赖
mvn dependency:purge-local-repository

# 重新编译
mvn clean install
```

### 问题4: JWT Token验证失败

**检查**:
- Token格式是否正确：`Bearer {token}` (注意空格)
- Token是否过期（默认7天）
- 是否在需要认证的接口携带了Token

---

## 📱 使用Postman测试（推荐）

### 1. 创建Collection
命名为 "PsyNote API"

### 2. 设置环境变量
- `base_url`: `http://localhost:8080`
- `token`: (登录后自动保存)

### 3. 登录接口设置
在 Tests 标签页添加：
```javascript
var jsonData = JSON.parse(responseBody);
if (jsonData.code === 200) {
    pm.environment.set("token", jsonData.data.token);
}
```

### 4. 其他接口使用
Headers 中添加：
```
Authorization: Bearer {{token}}
```

---

## 🎓 下一步

框架搭建完成后，你可以：

1. **完善RAG功能**
   - 集成向量数据库
   - 接入LLM API
   - 实现智能检索

2. **添加前端界面**
   - Vue.js / React
   - 调用后端API
   - 实现用户交互

3. **部署上线**
   - 打包成JAR
   - 配置生产环境
   - 部署到服务器

4. **性能优化**
   - 添加Redis缓存
   - 数据库索引优化
   - 异步处理任务

---

## 📞 需要帮助？

- 查看完整文档: `README.md`
- API测试示例: `API_TEST.md`
- 项目总结: `PROJECT_SUMMARY.md`
- Swagger文档: http://localhost:8080/swagger-ui.html

---

## ✨ 成功标志

如果你能看到Swagger页面并成功调用登录接口，恭喜你！🎉
PsyNote 项目已经成功启动！

现在可以开始开发你的智能课堂笔记系统了！
