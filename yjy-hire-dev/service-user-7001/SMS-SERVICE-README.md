# 企业级本地短信服务模拟系统

## 概述

本短信服务是一个企业级的短信发送模拟系统，专为开发环境设计。当没有申请腾讯云或阿里云短信SDK时，可以使用本系统在控制台模拟短信发送，便于开发和测试。

## 特性

- ✅ **企业级架构设计**：接口定义清晰，易于扩展
- ✅ **多种短信类型支持**：验证码、通知、营销、系统消息等
- ✅ **完整的模板管理**：预定义常用短信模板
- ✅ **验证码管理**：自动生成、缓存、验证
- ✅ **控制台美化输出**：格式化的短信展示
- ✅ **批量发送支持**：支持同时向多个号码发送
- ✅ **详细的日志记录**：完整的发送记录和状态跟踪
- ✅ **灵活的配置管理**：支持多种配置选项
- ✅ **RESTful API接口**：标准化的接口设计

## 快速开始

### 1. 配置文件

在 `application.yml` 或 `application-dev.yml` 中添加以下配置：

```yaml
sms:
  enabled: true
  provider: LOCAL_CONSOLE
  mock-mode: true
  sign-name: 云聘招聘
  daily-limit: 10
  code-expire-minutes: 5
```

### 2. 启动服务

启动 `service-user-7001` 服务后，短信服务将自动激活。

### 3. 测试接口

```bash
# 发送验证码
POST http://localhost:7001/api/sms/sendCode?phoneNumber=13800138000&type=LOGIN

# 验证验证码
POST http://localhost:7001/api/sms/verifyCode?phoneNumber=13800138000&code=123456&type=LOGIN

# 查看服务状态
GET http://localhost:7001/api/sms/status
```

## API 接口文档

### 1. 发送验证码
- **URL**: `/api/sms/sendCode`
- **Method**: POST
- **参数**:
  - `phoneNumber`: 手机号码（必填）
  - `type`: 业务类型（可选，默认LOGIN）

### 2. 验证验证码
- **URL**: `/api/sms/verifyCode`
- **Method**: POST
- **参数**:
  - `phoneNumber`: 手机号码（必填）
  - `code`: 验证码（必填）
  - `type`: 业务类型（可选）

### 3. 发送通知短信
- **URL**: `/api/sms/sendNotification`
- **Method**: POST
- **参数**:
  - `phoneNumber`: 手机号码（必填）
  - `templateCode`: 模板编码（必填）
  - `params`: 模板参数（JSON格式）

### 4. 批量发送
- **URL**: `/api/sms/sendBatch`
- **Method**: POST
- **参数**:
  - `phoneNumbers`: 手机号码，逗号分隔（必填）
  - `templateCode`: 模板编码（必填）
  - `params`: 模板参数（JSON格式）

### 5. 查询短信记录
- **URL**: `/api/sms/query/{messageId}`
- **Method**: GET
- **参数**:
  - `messageId`: 消息ID（路径参数）

## 预定义短信模板

| 模板编码 | 模板名称 | 业务类型 |
|---------|---------|---------|
| SMS_USER_REGISTER | 用户注册验证码 | 验证码 |
| SMS_USER_LOGIN | 用户登录验证码 | 验证码 |
| SMS_PASSWORD_RESET | 密码重置验证码 | 验证码 |
| SMS_INTERVIEW_INVITE | 面试邀请通知 | 通知 |
| SMS_INTERVIEW_REMINDER | 面试提醒 | 通知 |
| SMS_RESUME_VIEW | 简历被查看通知 | 通知 |
| SMS_JOB_RECOMMEND | 职位推荐通知 | 营销 |
| SMS_RESUME_DELIVERY | 简历投递成功 | 通知 |

## 控制台输出示例

```
┌──────────────────────────────────────────────────────────────────────────────┐
│                                 短信发送模拟器                                  │
├──────────────────────────────────────────────────────────────────────────────┤
│ 短信ID          : MSG_1693900800000_A1B2C3D4                                 │
│ 接收号码        : 13800138000                                                │
│ 短信类型        : VERIFICATION                                               │
│ 发送时间        : 2025-09-05 14:30:00                                       │
│ 发送状态        : SUCCESS                                                    │
├──────────────────────────────────────────────────────────────────────────────┤
│ 短信内容：                                                                    │
│   【云聘招聘】您的验证码是：123456，5分钟内有效，请勿泄露给他人。                  │
└──────────────────────────────────────────────────────────────────────────────┘
```

## 项目结构

```
com.imooc.sms/
├── service/          # 服务接口定义
│   └── SmsService.java
├── impl/            # 服务实现
│   └── LocalConsoleSmsServiceImpl.java
├── model/           # 数据模型
│   ├── SmsRequest.java
│   ├── SmsResponse.java
│   └── SmsRecord.java
├── enums/           # 枚举定义
│   ├── SmsTemplateEnum.java
│   └── SmsBusinessType.java
├── config/          # 配置类
│   └── SmsConfig.java
└── utils/           # 工具类
    └── SmsUtils.java
```

## 切换到生产环境

当您申请到腾讯云或阿里云短信服务后，只需：

1. 修改配置文件中的 `provider` 值
2. 填写对应的密钥信息
3. 实现对应的服务实现类（TencentSmsServiceImpl 或 AliyunSmsServiceImpl）
4. 系统将自动切换到真实短信发送

## 注意事项

1. **开发环境专用**：本系统仅用于开发和测试环境
2. **验证码安全**：生产环境不应在响应中返回验证码
3. **手机号验证**：系统会自动验证手机号格式
4. **频率限制**：建议实现发送频率限制功能
5. **日志记录**：所有短信发送都会记录日志

## 扩展建议

1. **数据库存储**：将短信记录保存到数据库
2. **Redis缓存**：使用Redis存储验证码
3. **异步发送**：实现消息队列异步发送
4. **监控告警**：添加短信发送监控和告警
5. **黑名单管理**：实现手机号黑名单功能
6. **统计分析**：添加短信发送统计功能

## 技术栈

- Spring Boot 2.x
- Spring MVC
- SLF4J + Logback
- Swagger API文档

## 作者

杨佳宇 - Enterprise Development Team

## 版本

v1.0.0 - 2025-09-05