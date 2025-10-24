# 短信服务文档中心

## 📚 文档导航

### 1. [短信服务使用指南](./短信服务使用指南.md)
完整的短信服务使用文档，包含：
- 系统概述和架构
- 工作原理详解
- API接口详细说明
- 核心组件文档
- 短信模板说明
- 验证码机制
- 代码示例
- 常见问题
- 扩展指南

**推荐**: 首次使用必读，全面了解短信服务

---

### 2. [Swagger快速开始](./Swagger快速开始.md)
Swagger/Knife4j API文档的快速入门指南，包含：
- Swagger访问地址
- 界面功能介绍
- 快速测试示例
- 常用接口演示
- 配置说明
- 常见问题解决

**推荐**: 5分钟快速上手 Swagger

---

## 🚀 快速开始（3步走）

### 第一步：启动服务

```bash
cd yjy-hire-dev/service-user-7001
mvn spring-boot:run
```

### 第二步：访问 Swagger 文档

浏览器打开：`http://localhost:7001/doc.html`

### 第三步：测试发送验证码

1. 在 Swagger 界面找到 **"发送验证码"** 接口
2. 点击 **"调试"**
3. 输入手机号：`13800138000`
4. 点击 **"发送"**
5. 查看控制台输出和响应结果

✅ 完成！

---

## 📖 核心功能

### 1. 验证码服务
- 发送验证码短信
- 验证码验证
- 5分钟有效期
- 自动缓存管理

### 2. 通知短信
- 面试邀请通知
- 简历查看通知
- 面试提醒
- 系统通知

### 3. 批量发送
- 支持多号码批量发送
- 职位推荐
- 营销短信

### 4. 短信查询
- 根据消息ID查询
- 查看发送状态
- 查看发送时间

---

## 🔗 快捷链接

### 服务地址
- **服务端口**: http://localhost:7001
- **Swagger文档**: http://localhost:7001/doc.html
- **Swagger UI**: http://localhost:7001/swagger-ui.html
- **健康检查**: http://localhost:7001/actuator/health

### API接口
- **发送验证码**: `POST /api/sms/sendCode`
- **验证验证码**: `POST /api/sms/verifyCode`
- **发送通知**: `POST /api/sms/sendNotification`
- **批量发送**: `POST /api/sms/sendBatch`
- **查询记录**: `GET /api/sms/query/{messageId}`
- **服务状态**: `GET /api/sms/status`

---

## 📋 短信模板列表

| 模板编码 | 名称 | 类型 |
|---------|------|------|
| SMS_USER_REGISTER | 用户注册验证码 | 验证码 |
| SMS_USER_LOGIN | 用户登录验证码 | 验证码 |
| SMS_PASSWORD_RESET | 密码重置验证码 | 验证码 |
| SMS_INTERVIEW_INVITE | 面试邀请通知 | 通知 |
| SMS_INTERVIEW_REMINDER | 面试提醒 | 通知 |
| SMS_RESUME_VIEW | 简历被查看通知 | 通知 |
| SMS_JOB_RECOMMEND | 职位推荐 | 营销 |
| SMS_RESUME_DELIVERY | 简历投递成功 | 通知 |

更多模板请查看[完整文档](./短信服务使用指南.md#短信模板)

---

## ⚙️ 配置文件

### 核心配置
```yaml
# application-dev.yml

# 短信服务配置
sms:
  enabled: true
  provider: LOCAL_CONSOLE
  mock-mode: true
  sign-name: 云聘招聘
  code-expire-minutes: 5

# Swagger配置
knife4j:
  enable: true
  production: false
```

---

## 🛠️ 项目结构

```
service-user-7001/
├── src/main/java/com/imooc/
│   ├── controller/
│   │   └── SmsController.java          # 短信控制器
│   ├── sms/
│   │   ├── service/
│   │   │   └── SmsService.java        # 服务接口
│   │   ├── impl/
│   │   │   └── LocalConsoleSmsServiceImpl.java  # 实现类
│   │   ├── model/
│   │   │   ├── SmsRequest.java        # 请求对象
│   │   │   └── SmsResponse.java       # 响应对象
│   │   ├── enums/
│   │   │   ├── SmsTemplateEnum.java   # 模板枚举
│   │   │   └── SmsBusinessType.java   # 业务类型
│   │   └── utils/
│   │       └── SmsUtils.java          # 工具类
│   └── config/
│       └── SwaggerConfig.java         # Swagger配置
└── doc/
    ├── README.md                      # 本文档
    ├── 短信服务使用指南.md             # 完整指南
    └── Swagger快速开始.md             # Swagger指南
```

---

## 💡 使用示例

### 发送验证码
```bash
curl -X POST "http://localhost:7001/api/sms/sendCode?phoneNumber=13800138000&type=LOGIN"
```

### 验证验证码
```bash
curl -X POST "http://localhost:7001/api/sms/verifyCode?phoneNumber=13800138000&code=123456&type=LOGIN"
```

### 发送通知
```bash
curl -X POST "http://localhost:7001/api/sms/sendNotification" \
  -H "Content-Type: application/json" \
  -d '{
    "phoneNumber": "13800138000",
    "templateCode": "SMS_INTERVIEW_INVITE",
    "params": {
      "name": "张三",
      "time": "2025年10月25日 14:00",
      "company": "云聘科技"
    }
  }'
```

更多示例请查看[完整文档](./短信服务使用指南.md#使用示例)

---

## ❓ 常见问题

### Q: 如何访问 Swagger 文档？
A: 启动服务后访问 `http://localhost:7001/doc.html`

### Q: 验证码有效期是多久？
A: 默认5分钟，可在配置文件中修改

### Q: 短信会真的发送吗？
A: 开发环境不会真实发送，只会在控制台打印

### Q: 如何切换到真实短信服务？
A: 查看[扩展指南](./短信服务使用指南.md#扩展指南)，了解如何集成腾讯云/阿里云

### Q: Swagger 显示 404？
A: 检查配置文件中的 `matching-strategy: ant_path_matcher`

更多问题请查看[常见问题](./短信服务使用指南.md#常见问题)

---

## 🔒 注意事项

### 开发环境
✅ 可以在响应中返回验证码（便于测试）
✅ 使用内存缓存存储验证码
✅ 控制台美化输出
✅ 启用 Swagger 文档

### 生产环境
❌ 不应返回验证码
❌ 应使用 Redis 缓存
❌ 应集成真实短信服务商
❌ 应禁用 Swagger 文档

---

## 📞 支持与反馈

- **文档问题**: 提交 Issue
- **功能建议**: 提交 PR
- **技术支持**: 联系开发团队

---

## 📝 更新日志

### v1.0.0 (2025-10-22)
- ✅ 初始版本发布
- ✅ 集成 Swagger/Knife4j
- ✅ 完整的短信服务功能
- ✅ 12种预定义模板
- ✅ 验证码缓存机制
- ✅ 详细的API文档

---

## 📚 相关资源

- [Spring Boot 官方文档](https://spring.io/projects/spring-boot)
- [Knife4j 官方文档](https://doc.xiaominfo.com/)
- [Swagger 官方文档](https://swagger.io/docs/)
- [腾讯云短信](https://cloud.tencent.com/document/product/382)
- [阿里云短信](https://help.aliyun.com/product/44282.html)

---

**版本**: v1.0.0
**更新时间**: 2025-10-22
**维护团队**: 云聘招聘开发团队
