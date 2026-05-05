# PsyNote API 测试示例 (使用 curl)

## 1. 用户注册
```bash
curl -X POST http://localhost:8080/api/v1/user/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "2026001",
    "password": "e10adc3949ba59abbe56e057f20f883e",
    "confirmPwd": "e10adc3949ba59abbe56e057f20f883e"
  }'
```
注意: password 是 "123456" 的MD5值

## 2. 用户登录
```bash
curl -X POST http://localhost:8080/api/v1/user/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "2026001",
    "password": "e10adc3949ba59abbe56e057f20f883e"
  }'
```

响应示例:
```json
{
  "code": 200,
  "msg": "登录成功",
  "data": {
    "userId": "u12345678901",
    "username": "2026001",
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
  }
}
```

将返回的 token 保存，后续请求需要使用。

## 3. 创建课程
```bash
curl -X POST http://localhost:8080/api/v1/course/create \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -d '{
    "courseName": "计算机网络",
    "courseCode": "CS301",
    "teacher": "张老师",
    "description": "计算机网络基础课程"
  }'
```

## 4. 获取课程列表
```bash
curl -X GET http://localhost:8080/api/v1/course/list \
  -H "Authorization: Bearer YOUR_TOKEN"
```

## 5. 创建知识库
```bash
curl -X POST http://localhost:8080/api/v1/knowledge/create \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -d '{
    "courseId": "c12345678901",
    "kbName": "第一章笔记"
  }'
```

## 6. 上传文件
```bash
curl -X POST http://localhost:8080/api/v1/knowledge/upload \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -F "courseId=c12345678901" \
  -F "kbId=kb12345678901" \
  -F "file=@/path/to/your/file.pdf"
```

## 7. 获取知识库文件列表
```bash
curl -X GET "http://localhost:8080/api/v1/knowledge/file/list?kbId=kb12345678901" \
  -H "Authorization: Bearer YOUR_TOKEN"
```

## 8. 智能问答
```bash
curl -X POST http://localhost:8080/api/v1/qa/ask \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -d '{
    "courseId": "c12345678901",
    "kbId": "kb12345678901",
    "question": "TCP和UDP的区别是什么？"
  }'
```

## 9. 生成试题
```bash
curl -X POST http://localhost:8080/api/v1/exam/generate \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -d '{
    "courseId": "c12345678901",
    "kbId": "kb12345678901",
    "type": "select",
    "count": 5
  }'
```

## 10. 获取问答历史
```bash
curl -X GET "http://localhost:8080/api/v1/history/qa?courseId=c12345678901" \
  -H "Authorization: Bearer YOUR_TOKEN"
```

## 11. 添加收藏
```bash
curl -X POST http://localhost:8080/api/v1/collect/add \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -d '{
    "type": "qa",
    "targetId": "qa12345678901"
  }'
```

## 12. 获取收藏列表
```bash
curl -X GET "http://localhost:8080/api/v1/collect/list?type=qa" \
  -H "Authorization: Bearer YOUR_TOKEN"
```

## 使用 Postman 测试

你也可以使用 Postman 进行测试：

1. 导入环境变量，设置 `base_url` 为 `http://localhost:8080`
2. 登录后将 token 保存到环境变量 `token`
3. 在其他请求的 Headers 中添加: `Authorization: Bearer {{token}}`

## 注意事项

1. 所有需要认证的接口都需要在 Header 中携带 Token
2. Token 格式: `Bearer {token}` (注意 Bearer 后面有空格)
3. 密码需要使用 MD5 加密后传输
4. 文件上传使用 multipart/form-data 格式
5. 默认端口为 8080，可在 application.properties 中修改
spring.datasource.username=root
spring.datasource.password=056433
spring.datasource.username=root
spring.datasource.password=056433
