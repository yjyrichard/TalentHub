# Nacos 配置指南

## 概述

本项目使用 Nacos 作为配置中心和服务注册中心，实现微服务的配置统一管理和动态刷新。

## Nacos 服务器信息

- **地址**: YOUR_SERVER:PORT
- **控制台**: http://111.170.33.18:14888/nacos
- **命名空间**: public（默认）
- **分组**: DEFAULT_GROUP（默认）

## 配置文件说明

### 1. 共享配置文件

#### jwt_config.yml
JWT 认证相关配置，所有需要 JWT 功能的微服务都需要加载此配置。

```yaml
jwt:
  key: xxxxxxxx
```

**使用场景**:
- gateway-8000（网关服务）
- auth-service-8111（认证服务）
- 其他需要验证 JWT 的微服务

### 2. 微服务配置文件命名规范

Nacos 会按照以下规则查找配置文件：

```
${spring.application.name}-${spring.profiles.active}.${file-extension}
```

**示例**:
- `gateway-service-dev.yml` - 网关服务开发环境配置
- `user-service-dev.yml` - 用户服务开发环境配置
- `auth-service-dev.yml` - 认证服务开发环境配置

## 微服务配置集成

### 1. 添加依赖

在 `hire-common` 模块中已包含 Nacos 相关依赖：

```xml
<!-- Nacos 配置中心 -->
<dependency>
    <groupId>com.alibaba.cloud</groupId>
    <artifactId>spring-cloud-starter-alibaba-nacos-config</artifactId>
</dependency>

<!-- Nacos 服务发现 -->
<dependency>
    <groupId>com.alibaba.cloud</groupId>
    <artifactId>spring-cloud-starter-alibaba-nacos-discovery</artifactId>
</dependency>

<!-- bootstrap 配置加载 -->
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-bootstrap</artifactId>
</dependency>
```

### 2. bootstrap.yml 配置

在各微服务的 `src/main/resources/bootstrap.yml` 中配置：

#### 基础配置示例

```yaml
spring:
  application:
    name: gateway-service  # 微服务名称
  cloud:
    nacos:
      config:
        server-addr: 111.170.33.18:14888  # Nacos 地址
        file-extension: yml                # 配置文件扩展名
      discovery:
        server-addr: 111.170.33.18:14888  # 服务发现地址
```

#### 加载共享配置

如果需要加载共享配置文件（如 `jwt_config.yml`），添加 `shared-configs` 配置：

```yaml
spring:
  application:
    name: gateway-service
  cloud:
    nacos:
      config:
        server-addr: 111.170.33.18:14888
        file-extension: yml
        # 加载共享配置文件
        shared-configs:
          - data-id: jwt_config.yml
            refresh: true  # 启用动态刷新
      discovery:
        server-addr: 111.170.33.18:14888
```

#### 多配置文件加载

如果需要加载多个共享配置：

```yaml
spring:
  cloud:
    nacos:
      config:
        server-addr: 111.170.33.18:14888
        file-extension: yml
        shared-configs:
          - data-id: jwt_config.yml
            refresh: true
          - data-id: redis_config.yml
            refresh: true
          - data-id: datasource_config.yml
            refresh: true
```

### 3. 启用动态刷新

在需要动态刷新配置的 Bean 上添加 `@RefreshScope` 注解：

```java
@Component
@RefreshScope  // 启用配置动态刷新
public class JWTUtils {

    @Value("${jwt.key}")
    private String JWT_KEY;

    // ...
}
```

## 配置优先级

Nacos 配置加载优先级（从高到低）：

1. 微服务特定配置：`${spring.application.name}-${spring.profiles.active}.${file-extension}`
2. 微服务默认配置：`${spring.application.name}.${file-extension}`
3. 共享配置：`shared-configs` 中定义的配置文件
4. 本地配置：`application.yml` / `application-{profile}.yml`

**注意**: 同名配置项会被优先级高的覆盖。

## 常见问题排查

### 1. 配置加载失败

**错误**: `Could not resolve placeholder 'xxx' in value "${xxx}"`

**原因**:
- Nacos 配置文件不存在或命名不正确
- 未添加 `shared-configs` 配置
- Nacos 连接失败

**解决方法**:
1. 检查 Nacos 控制台是否存在对应配置文件
2. 检查配置文件命名是否符合规范
3. 查看启动日志，确认 Nacos 连接是否成功
4. 验证 `bootstrap.yml` 配置是否正确

### 2. 配置不生效

**原因**:
- 未使用 `@RefreshScope` 注解
- 配置优先级被覆盖
- 配置格式错误

**解决方法**:
1. 在需要刷新的 Bean 上添加 `@RefreshScope`
2. 检查配置优先级，确保没有被本地配置覆盖
3. 验证 Nacos 配置文件的 YAML 格式是否正确

### 3. 连接 Nacos 失败

**检查清单**:
- [ ] 网络是否可达：`ping 111.170.33.18`
- [ ] 端口是否开放：`telnet 111.170.33.18 14888`
- [ ] `bootstrap.yml` 中的地址是否正确
- [ ] Nacos 依赖是否正确引入

## 最佳实践

### 1. 配置分类管理

- **共享配置**: 多个服务共用的配置（如 JWT、Redis、数据库等）
- **服务特定配置**: 单个服务独有的配置（如路由规则、业务参数等）

### 2. 环境隔离

使用不同的命名空间或配置文件后缀区分环境：

- `xxx-dev.yml` - 开发环境
- `xxx-test.yml` - 测试环境
- `xxx-prod.yml` - 生产环境

### 3. 敏感信息保护

对于敏感配置（如数据库密码、密钥等）：
- 使用 Nacos 的加密配置功能
- 或使用专门的密钥管理服务
- 不要将敏感信息提交到代码仓库

### 4. 配置版本管理

- 利用 Nacos 的历史版本功能
- 修改配置前先备份
- 重要变更做好记录

## 项目中的配置示例

### gateway-8000 服务

**bootstrap.yml**:
```yaml
spring:
  application:
    name: gateway-service
  cloud:
    nacos:
      config:
        server-addr: 111.170.33.18:14888
        file-extension: yml
        shared-configs:
          - data-id: jwt_config.yml
            refresh: true
      discovery:
        server-addr: 111.170.33.18:14888
```

**Nacos 配置 (jwt_config.yml)**:
```yaml
jwt:
  key: imooc_123456789_123456789
```

### auth-service-8111 服务

**bootstrap.yml**:
```yaml
spring:
  application:
    name: auth-service
  cloud:
    nacos:
      config:
        server-addr: 111.170.33.18:14888
        file-extension: yml
        shared-configs:
          - data-id: jwt_config.yml
            refresh: true
      discovery:
        server-addr: 111.170.33.18:14888
```

## 参考资料

- [Nacos 官方文档](https://nacos.io/zh-cn/docs/what-is-nacos.html)
- [Spring Cloud Alibaba Nacos Config](https://github.com/alibaba/spring-cloud-alibaba/wiki/Nacos-config)
- [Spring Cloud Alibaba Nacos Discovery](https://github.com/alibaba/spring-cloud-alibaba/wiki/Nacos-discovery)
