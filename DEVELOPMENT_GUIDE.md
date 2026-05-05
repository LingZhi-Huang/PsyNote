# PsyNote 开发规范

## 📐 代码规范

### 1. 命名规范

#### 类命名
- **Controller**: `{Module}Controller` (如: `UserController`)
- **Service接口**: `{Module}Service` (如: `UserService`)
- **Service实现**: `{Module}ServiceImpl` (如: `UserServiceImpl`)
- **Mapper**: `{Module}Mapper` (如: `UserMapper`)
- **Entity**: 实体名称 (如: `User`, `Course`)
- **DTO**: 
  - 请求: `{Action}Request` (如: `LoginRequest`)
  - 响应: `{Action}Response` (如: `LoginResponse`)
- **Exception**: `{Type}Exception` (如: `BusinessException`)
- **Util**: `{Function}Util` (如: `JwtUtil`)

#### 方法命名
- **查询**: `get/find/query/list` 开头
  - `getUserById()`, `findByUsername()`, `listCourses()`
- **新增**: `create/add/insert/save` 开头
  - `createUser()`, `addCourse()`
- **修改**: `update/modify` 开头
  - `updateUser()`, `modifyCourse()`
- **删除**: `delete/remove` 开头
  - `deleteUser()`, `removeCourse()`
- **判断**: `is/has/can` 开头
  - `isExist()`, `hasPermission()`

#### 变量命名
- 使用驼峰命名法 (camelCase)
- 布尔类型: `is`, `has`, `can` 前缀
  - `isValid`, `hasPermission`, `canAccess`
- 集合类型: 复数形式
  - `users`, `courses`, `fileList`

### 2. 注释规范

#### 类注释
```java
/**
 * 用户服务实现
 * 
 * @author PsyNote Team
 * @since 1.0
 */
@Service
public class UserServiceImpl implements UserService {
}
```

#### 方法注释
```java
/**
 * 用户登录
 * 
 * @param request 登录请求
 * @return 登录响应(包含Token)
 * @throws BusinessException 用户名或密码错误时抛出
 */
@Override
public LoginResponse login(LoginRequest request) {
    // 实现代码
}
```

#### 字段注释
```java
@Data
public class User {
    private String userId;      // 用户ID
    private String username;    // 用户名/学号
    private String password;    // 密码(MD5加密)
}
```

### 3. 代码格式

#### 缩进
- 使用4个空格缩进（不使用Tab）

#### 大括号
```java
// 正确
if (condition) {
    // code
} else {
    // code
}

// 错误
if (condition)
{
    // code
}
else {
    // code
}
```

#### 空行
- 方法之间空1行
- 逻辑块之间空1行
- 类成员之间空1行

---

## 🏗️ 架构规范

### 1. 分层架构

```
Controller (控制层)
    ↓ 接收请求、参数校验、返回响应
Service (业务层)
    ↓ 业务逻辑处理、事务管理
Mapper (数据访问层)
    ↓ 数据库CRUD操作
Entity (实体层)
    ↓ 数据模型
```

**规则**:
- ❌ Controller 不能直接调用 Mapper
- ❌ Controller 不能直接操作 Entity（使用DTO）
- ✅ 必须遵循: Controller → Service → Mapper

### 2. 包结构规范

```
com.psynote.psynote
├── common/          # 通用类（Result, ResultCode）
├── config/          # 配置类
├── controller/      # 控制器
├── dto/             # 数据传输对象
│   ├── request/     # 请求DTO
│   └── response/    # 响应DTO
├── entity/          # 实体类
├── exception/       # 异常类
├── mapper/          # MyBatis Mapper
├── service/         # 服务接口
│   └── impl/        # 服务实现
└── util/            # 工具类
```

### 3. 依赖注入

**推荐**: 构造器注入（使用 `@RequiredArgsConstructor`）

```java
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    
    private final UserMapper userMapper;
    private final JwtUtil jwtUtil;
}
```

**不推荐**: 字段注入
```java
@Service
public class UserServiceImpl implements UserService {
    
    @Autowired  // ❌ 避免使用
    private UserMapper userMapper;
}
```

---

## 🔒 安全规范

### 1. 密码处理
- ✅ 使用MD5/BCrypt加密存储
- ❌ 禁止明文存储密码
- ❌ 禁止在日志中打印密码

### 2. Token验证
- ✅ 所有需要认证的接口必须验证Token
- ✅ Token放在Header: `Authorization: Bearer {token}`
- ✅ 敏感操作二次验证

### 3. SQL注入防护
- ✅ 使用MyBatis参数化查询 (`#{param}`)
- ❌ 禁止字符串拼接SQL

### 4. 文件上传
- ✅ 验证文件类型和大小
- ✅ 使用随机文件名
- ✅ 存储在非Web目录
- ❌ 禁止直接执行上传的文件

---

## 📝 API设计规范

### 1. RESTful规范

| HTTP方法 | 操作 | 示例 |
|---------|------|------|
| GET | 查询 | `GET /api/v1/course/list` |
| POST | 创建 | `POST /api/v1/course/create` |
| PUT | 更新 | `PUT /api/v1/course/update/{id}` |
| DELETE | 删除 | `DELETE /api/v1/course/delete/{id}` |

### 2. URL规范
- 使用小写字母
- 使用连字符 `-` 分隔单词
- 版本控制在URL中: `/api/v1/`
- 资源使用名词，不使用动词

**正确**:
```
/api/v1/user/login
/api/v1/course/list
```

**错误**:
```
/api/v1/getUser
/api/v1/queryCourse
```

### 3. 响应格式

**成功响应**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "userId": "u123",
    "username": "test"
  }
}
```

**失败响应**:
```json
{
  "code": 401,
  "msg": "未登录 / Token 过期",
  "data": null
}
```

### 4. 错误码规范

| 范围 | 说明 |
|------|------|
| 2xx | 成功 |
| 4xx | 客户端错误 |
| 5xx | 服务器错误 |
| 6xx | 业务错误 |

---

## 💾 数据库规范

### 1. 表命名
- 使用小写字母和下划线
- 单数形式: `user` 而非 `users`
- 有意义的名称

### 2. 字段命名
- 使用小写字母和下划线
- 主键: `{table}_id` 或 `id`
- 外键: `{ref_table}_id`
- 时间字段: `create_time`, `update_time`

### 3. 索引规范
- 主键自动创建索引
- 外键创建索引
- 频繁查询的字段创建索引
- 联合索引注意最左前缀原则

### 4. SQL编写
- ✅ 明确指定字段，不使用 `SELECT *`
- ✅ 使用分页查询大数据量
- ✅ 添加必要的WHERE条件
- ❌ 避免在循环中执行SQL

---

## 🧪 测试规范

### 1. 单元测试
```java
@SpringBootTest
class UserServiceTest {
    
    @Autowired
    private UserService userService;
    
    @Test
    void testLogin() {
        LoginRequest request = new LoginRequest();
        request.setUsername("test");
        request.setPassword("123456");
        
        LoginResponse response = userService.login(request);
        assertNotNull(response.getToken());
    }
}
```

### 2. 接口测试
- 使用Postman或curl测试
- 覆盖正常和异常情况
- 保存测试用例

---

## 📦 Git规范

### 1. 分支管理
- `main`: 主分支（生产环境）
- `develop`: 开发分支
- `feature/xxx`: 功能分支
- `bugfix/xxx`: 修复分支

### 2. Commit规范

**格式**: `<type>: <subject>`

**Type类型**:
- `feat`: 新功能
- `fix`: 修复bug
- `docs`: 文档更新
- `style`: 代码格式
- `refactor`: 重构
- `test`: 测试相关
- `chore`: 构建/工具

**示例**:
```bash
git commit -m "feat: 添加用户登录功能"
git commit -m "fix: 修复Token验证失败问题"
git commit -m "docs: 更新API文档"
```

---

## ⚡ 性能规范

### 1. 数据库优化
- ✅ 添加合适的索引
- ✅ 使用连接池
- ✅ 批量操作代替循环
- ❌ 避免N+1查询

### 2. 缓存策略
- 热点数据使用Redis缓存
- 设置合理的过期时间
- 注意缓存一致性

### 3. 异步处理
- 耗时操作异步执行
- 使用线程池管理
- 文件上传、邮件发送等

---

## 📖 文档规范

### 1. Swagger注解
```java
@Tag(name = "用户认证模块")
@RestController
@RequestMapping("/api/v1/user")
public class UserController {
    
    @Operation(summary = "用户登录")
    @PostMapping("/login")
    public Result<LoginResponse> login(@RequestBody LoginRequest request) {
        // ...
    }
}
```

### 2. README文档
- 项目简介
- 技术栈
- 快速开始
- API说明
- 部署指南

---

## 🎯 最佳实践

### 1. 异常处理
```java
// ✅ 使用自定义异常
if (user == null) {
    throw new BusinessException(ResultCode.UNAUTHORIZED, "用户不存在");
}

// ❌ 避免返回null或错误码
if (user == null) {
    return null;
}
```

### 2. 参数校验
```java
// ✅ 在Controller层校验
@PostMapping("/register")
public Result<Void> register(@Valid @RequestBody RegisterRequest request) {
    // ...
}

// ✅ 在Service层再次校验
public void register(RegisterRequest request) {
    if (request.getPassword() == null) {
        throw new BusinessException("密码不能为空");
    }
}
```

### 3. 日志记录
```java
@Slf4j
@Service
public class UserServiceImpl implements UserService {
    
    public LoginResponse login(LoginRequest request) {
        log.info("用户登录: {}", request.getUsername());
        try {
            // 业务逻辑
        } catch (Exception e) {
            log.error("登录失败", e);
            throw new BusinessException("登录失败");
        }
    }
}
```

---

## 📋 Code Review清单

提交代码前检查：
- [ ] 代码符合命名规范
- [ ] 添加了必要的注释
- [ ] 没有硬编码的配置
- [ ] 异常处理完整
- [ ] 日志记录合理
- [ ] SQL无注入风险
- [ ] 接口有Swagger文档
- [ ] 通过了单元测试
- [ ] 没有调试代码
- [ ] .gitignore已更新

---

## 🔄 持续改进

- 定期Review代码
- 收集团队反馈
- 更新开发规范
- 分享最佳实践

---

**记住**: 规范是为了提高代码质量和团队协作效率，不是束缚。在实际开发中灵活运用！
