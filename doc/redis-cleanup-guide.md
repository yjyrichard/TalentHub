# Redis 清理命令

## Windows 环境下清理 IPv6 格式的异常键

### 方法1：使用 Redis Desktop Manager 或 Another Redis Desktop Manager
1. 连接到 Redis
2. 展开 `mobile > smscode > 0` 节点
3. 右键删除所有 `0` 开头的键

### 方法2：使用 redis-cli 命令
```bash
# 1. 查看所有异常键
redis-cli --scan --pattern "mobile:smscode:0:*"

# 2. 删除这些键
# Windows CMD
for /f %i in ('redis-cli --scan --pattern "mobile:smscode:0:*"') do redis-cli DEL %i

# Windows PowerShell
redis-cli --scan --pattern "mobile:smscode:0:*" | ForEach-Object { redis-cli DEL $_ }

# 3. 验证删除结果
redis-cli KEYS "mobile:smscode:*"
```

### 方法3：删除所有 mobile:smscode 相关键（谨慎使用）
```bash
# 删除所有 mobile:smscode 开头的键
redis-cli EVAL "return redis.call('del', unpack(redis.call('keys', 'mobile:smscode:*')))" 0
```

## 预防措施

修复后，Redis 键的格式会变为：
- IP 限制键：`mobile:smscode:IP:127.0.0.1`
- 验证码键：`mobile:smscode:13456789001`

不会再出现 IPv6 格式的多层嵌套 `0` 键。
