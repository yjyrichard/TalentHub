#!/bin/bash

# 清理 Redis 中的异常键
# 使用方法: bash clean-redis-keys.sh

echo "开始清理 Redis 中的异常键..."

# 清理包含 0:0:0:0 的 IPv6 格式键
redis-cli --scan --pattern "mobile:smscode:0:*" | while read key; do
    echo "删除键: $key"
    redis-cli DEL "$key"
done

# 清理所有 mobile:smscode:IP: 开头的旧格式键（如果需要）
# redis-cli --scan --pattern "mobile:smscode:IP:0:*" | while read key; do
#     echo "删除键: $key"
#     redis-cli DEL "$key"
# done

echo "清理完成！"

# 显示当前所有 mobile:smscode 相关的键
echo ""
echo "当前 mobile:smscode 相关的键："
redis-cli --scan --pattern "mobile:smscode:*"
