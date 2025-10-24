# Swagger/Knife4j 快速开始指南

## 一、访问 Swagger 文档

### 1. 启动服务

```bash
# 启动 service-user-7001 服务
cd yjy-hire-dev/service-user-7001
mvn spring-boot:run
```

### 2. 访问文档地址

服务启动成功后，在浏览器访问：

**Knife4j 文档（推荐）**
```
http://localhost:7001/doc.html
```

**Swagger UI（原生）**
```
http://localhost:7001/swagger-ui.html
```

---

## 二、Swagger 界面导览

### 主要功能区

```
┌─────────────────────────────────────────────────────────────┐
│  云聘招聘 - 用户服务 API文档          [搜索框]    [导出]    │
├─────────────┬───────────────────────────────────────────────┤
│             │                                               │
│ 📂 首页     │  API接口详情                                  │
│             │  ┌─────────────────────────────────────────┐ │
│ 📂 接口文档 │  │ POST /api/sms/sendCode                  │ │
│  ├ 短信服务 │  │ 发送验证码                               │ │
│  │ ├ 发送验证码│  ├─ 接口描述                            │ │
│  │ ├ 验证验证码│  ├─ 请求参数                            │ │
│  │ ├ 发送通知  │  ├─ 响应示例                            │ │
│  │ ├ 批量发送  │  └─ [调试] [文档]                       │ │
│  │ └ 查询记录  │  └─────────────────────────────────────┘ │
│             │                                               │
│ 📂 数据模型 │                                               │
│  ├ SmsRequest│                                               │
│  ├ SmsResponse│                                              │
│  └ ...      │                                               │
└─────────────┴───────────────────────────────────────────────┘
```

---

## 三、快速测试接口

### 示例：测试"发送验证码"接口

#### 步骤 1：选择接口
1. 在左侧菜单找到 **"短信服务测试接口"**
2. 展开后点击 **"发送验证码"**

#### 步骤 2：切换到调试模式
点击页面右上角的 **"调试"** 标签

#### 步骤 3：填写参数
- `phoneNumber`: 13800138000
- `type`: LOGIN

#### 步骤 4：发送请求
点击 **"发送"** 按钮

#### 步骤 5：查看结果
- ✅ **响应状态**: 200 OK
- ✅ **响应时间**: 约50ms
- ✅ **响应内容**:
```json
{
  "code": 200,
  "msg": "OK",
  "data": {
    "messageId": "MSG_1729580800000_A1B2C3D4",
    "message": "验证码发送成功",
    "code": "123456"
  }
}
```

#### 步骤 6：查看控制台
在IDEA控制台可以看到美化的短信内容输出

---

## 四、常用接口测试示例

### 1. 发送验证码

**接口**: `POST /api/sms/sendCode`

**参数**:
```
phoneNumber: 13800138000
type: LOGIN
```

**预期响应**:
```json
{
  "code": 200,
  "data": {
    "messageId": "MSG_xxx",
    "message": "验证码发送成功",
    "code": "123456"
  }
}
```

---

### 2. 验证验证码

**接口**: `POST /api/sms/verifyCode`

**参数**:
```
phoneNumber: 13800138000
code: 123456
type: LOGIN
```

**成功响应**:
```json
{
  "code": 200,
  "msg": "OK",
  "data": "验证码验证成功"
}
```

**失败响应**:
```json
{
  "code": 400,
  "msg": "验证码错误或已过期",
  "data": null
}
```

---

### 3. 发送通知短信

**接口**: `POST /api/sms/sendNotification`

**参数**:
```
phoneNumber: 13800138000
templateCode: SMS_INTERVIEW_INVITE
```

**请求体** (application/json):
```json
{
  "name": "张三",
  "time": "2025年10月25日 14:00",
  "company": "云聘科技有限公司",
  "address": "北京市朝阳区望京SOHO"
}
```

**响应**:
```json
{
  "code": 200,
  "data": {
    "messageId": "MSG_xxx",
    "message": "通知发送成功"
  }
}
```

---

### 4. 批量发送

**接口**: `POST /api/sms/sendBatch`

**参数**:
```
phoneNumbers: 13800138000,13900139000,13700137000
templateCode: SMS_JOB_RECOMMEND
```

**请求体**:
```json
{
  "jobTitle": "高级Java工程师",
  "salary": "25K-40K",
  "company": "腾讯科技"
}
```

---

### 5. 查询短信记录

**接口**: `GET /api/sms/query/{messageId}`

**路径参数**:
```
messageId: MSG_1729580800000_A1B2C3D4
```

---

### 6. 查看服务状态

**接口**: `GET /api/sms/status`

**无需参数**

**响应**:
```json
{
  "code": 200,
  "data": {
    "provider": "LOCAL_CONSOLE",
    "enabled": true,
    "mockMode": true,
    "signName": "【云聘招聘】"
  }
}
```

---

## 五、Swagger 高级功能

### 1. 导出离线文档

1. 点击页面右上角的 **"文档管理"**
2. 选择 **"离线文档"**
3. 选择格式：
   - Markdown
   - HTML
   - Word

### 2. 全局参数设置

如果某些接口需要统一的Header（如Token），可以：

1. 点击 **"全局参数设置"**
2. 添加参数：
   - 参数名：`Authorization`
   - 参数值：`Bearer your-token`
   - 参数位置：`header`
3. 保存后所有请求都会自动带上

### 3. 搜索接口

在页面顶部的搜索框中输入关键字，快速定位接口。

### 4. 查看数据模型

点击左侧 **"数据模型"** 菜单，可以查看：
- `SmsRequest` - 短信请求对象
- `SmsResponse` - 短信响应对象
- `GraceJSONResult` - 统一响应对象

---

## 六、配置说明

### 依赖配置

**hire-api/pom.xml**:
```xml
<dependency>
    <groupId>com.github.xiaoymin</groupId>
    <artifactId>knife4j-spring-boot-starter</artifactId>
</dependency>
```

### Swagger配置类

**SwaggerConfig.java** 位置:
```
service-user-7001/src/main/java/com/imooc/config/SwaggerConfig.java
```

核心配置：
```java
@Configuration
@EnableSwagger2
@EnableKnife4j
public class SwaggerConfig {

    @Bean
    public Docket createRestApi() {
        return new Docket(DocumentationType.SWAGGER_2)
                .apiInfo(apiInfo())
                .select()
                .apis(RequestHandlerSelectors.basePackage("com.imooc.controller"))
                .paths(PathSelectors.any())
                .build();
    }
}
```

### YAML配置

**application-dev.yml**:
```yaml
knife4j:
  enable: true
  production: false
  basic:
    enable: false

spring:
  mvc:
    pathmatch:
      matching-strategy: ant_path_matcher
```

---

## 七、常见问题

### Q1: 访问 doc.html 显示 404

**解决方法**:
1. 检查服务是否启动成功
2. 确认端口是 7001
3. 检查 `application-dev.yml` 中的 `matching-strategy` 配置
4. 清理项目重新编译: `mvn clean install`

### Q2: 接口列表为空

**可能原因**:
- Controller 包路径配置错误
- Controller 类缺少 `@RestController` 注解

**检查**:
```java
// SwaggerConfig.java
.apis(RequestHandlerSelectors.basePackage("com.imooc.controller"))
```

### Q3: 参数说明不显示

**原因**: Controller 方法缺少 Swagger 注解

**解决**:
```java
@ApiOperation(value = "接口名称", notes = "接口说明")
@PostMapping("/xxx")
public GraceJSONResult xxx(
    @ApiParam(name = "参数名", value = "参数说明", required = true)
    @RequestParam String param) {
    // ...
}
```

### Q4: 中文显示乱码

**解决**:
```yaml
spring:
  http:
    encoding:
      charset: UTF-8
      force: true
```

---

## 八、Swagger注解速查表

### Controller层注解

```java
@Api(tags = "接口分组名称")
public class XxxController { }
```

### 方法注解

```java
@ApiOperation(value = "接口名称", notes = "详细说明")
@PostMapping("/xxx")
public GraceJSONResult xxx() { }
```

### 参数注解

```java
// 简单参数
@ApiParam(name = "参数名", value = "说明", required = true)
@RequestParam String param

// 请求体
@ApiParam(name = "请求体", value = "说明")
@RequestBody SmsRequest request
```

### 实体类注解

```java
@ApiModel("短信请求对象")
public class SmsRequest {

    @ApiModelProperty(value = "手机号", required = true, example = "13800138000")
    private String phoneNumber;

    @ApiModelProperty(value = "模板编码", example = "SMS_LOGIN")
    private String templateCode;
}
```

### 响应注解

```java
@ApiResponses({
    @ApiResponse(code = 200, message = "成功"),
    @ApiResponse(code = 400, message = "参数错误"),
    @ApiResponse(code = 500, message = "服务器错误")
})
```

---

## 九、生产环境配置

⚠️ **重要**: 生产环境必须禁用 Swagger！

### 方法1：Profile控制

```java
@Configuration
@EnableSwagger2
@Profile({"dev", "test"})  // 仅开发和测试环境启用
public class SwaggerConfig { }
```

### 方法2：配置文件控制

```yaml
# application-prod.yml
knife4j:
  production: true
  basic:
    enable: true
    username: admin
    password: your-secure-password
```

---

## 十、与 Postman 对比

| 功能 | Swagger | Postman |
|-----|---------|---------|
| 文档自动生成 | ✅ 自动 | ❌ 手动 |
| 在线测试 | ✅ | ✅ |
| 环境管理 | ❌ | ✅ |
| 测试脚本 | ❌ | ✅ |
| 团队协作 | ✅ 免费 | 💰 付费 |

**推荐**:
- **开发**: Swagger 快速测试
- **测试**: Postman 复杂场景
- **生产**: 禁用 Swagger

---

## 相关文档

- [完整使用指南](./短信服务使用指南.md)
- [Knife4j官方文档](https://doc.xiaominfo.com/)
- [Swagger官方文档](https://swagger.io/docs/)

---

**文档版本**: v1.0
**最后更新**: 2025-10-22
**作者**: 云聘招聘开发团队
