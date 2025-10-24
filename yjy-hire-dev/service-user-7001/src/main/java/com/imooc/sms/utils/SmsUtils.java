package com.imooc.sms.utils;

import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/**
 * 短信服务工具类
 * 
 * @author Yangjiayu
 * @version 1.0.0
 * @since 2025-09-05
 */
public class SmsUtils {
    
    private static final SecureRandom RANDOM = new SecureRandom();
    private static final Pattern PHONE_PATTERN = Pattern.compile("^1[3-9]\\d{9}$");
    private static final Pattern TEMPLATE_VAR_PATTERN = Pattern.compile("\\{([^}]+)\\}");
    
    /**
     * 验证码缓存（生产环境应使用Redis）
     */
    private static final Map<String, CodeCache> CODE_CACHE = new ConcurrentHashMap<>();
    
    /**
     * 生成数字验证码
     * 
     * @param length 验证码长度
     * @return 验证码
     */
    public static String generateNumberCode(int length) {
        if (length <= 0 || length > 10) {
            throw new IllegalArgumentException("验证码长度必须在1-10之间");
        }
        
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < length; i++) {
            code.append(RANDOM.nextInt(10));
        }
        return code.toString();
    }
    
    /**
     * 生成默认6位数字验证码
     */
    public static String generateCode() {
        return generateNumberCode(6);
    }
    
    /**
     * 生成字母数字混合验证码
     * 
     * @param length 验证码长度
     * @return 验证码
     */
    public static String generateAlphaNumericCode(int length) {
        if (length <= 0 || length > 20) {
            throw new IllegalArgumentException("验证码长度必须在1-20之间");
        }
        
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder code = new StringBuilder();
        
        for (int i = 0; i < length; i++) {
            code.append(chars.charAt(RANDOM.nextInt(chars.length())));
        }
        
        return code.toString();
    }
    
    /**
     * 验证手机号格式
     * 
     * @param phoneNumber 手机号
     * @return 是否有效
     */
    public static boolean validatePhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            return false;
        }
        return PHONE_PATTERN.matcher(phoneNumber.trim()).matches();
    }
    
    /**
     * 脱敏手机号
     * 
     * @param phoneNumber 手机号
     * @return 脱敏后的手机号
     */
    public static String maskPhoneNumber(String phoneNumber) {
        if (!validatePhoneNumber(phoneNumber)) {
            return phoneNumber;
        }
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }
    
    /**
     * 保存验证码到缓存
     * 
     * @param key 缓存键（通常是手机号+业务类型）
     * @param code 验证码
     * @param expireMinutes 过期时间（分钟）
     */
    public static void saveCode(String key, String code, int expireMinutes) {
        long expireTime = System.currentTimeMillis() + TimeUnit.MINUTES.toMillis(expireMinutes);
        CODE_CACHE.put(key, new CodeCache(code, expireTime));
        
        // 清理过期的验证码
        cleanExpiredCodes();
    }
    
    /**
     * 验证验证码
     * 
     * @param key 缓存键
     * @param code 用户输入的验证码
     * @return 验证结果
     */
    public static boolean verifyCode(String key, String code) {
        if (key == null || code == null) {
            return false;
        }
        
        CodeCache cached = CODE_CACHE.get(key);
        if (cached == null) {
            return false;
        }
        
        // 检查是否过期
        if (System.currentTimeMillis() > cached.expireTime) {
            CODE_CACHE.remove(key);
            return false;
        }
        
        // 验证码匹配
        boolean matched = code.equalsIgnoreCase(cached.code);
        if (matched) {
            // 验证成功后删除验证码
            CODE_CACHE.remove(key);
        }
        
        return matched;
    }
    
    /**
     * 获取缓存的验证码（仅用于测试）
     */
    public static String getCachedCode(String key) {
        CodeCache cached = CODE_CACHE.get(key);
        if (cached != null && System.currentTimeMillis() <= cached.expireTime) {
            return cached.code;
        }
        return null;
    }
    
    /**
     * 清理过期的验证码
     */
    private static void cleanExpiredCodes() {
        long currentTime = System.currentTimeMillis();
        CODE_CACHE.entrySet().removeIf(entry -> 
            entry.getValue().expireTime < currentTime
        );
    }
    
    /**
     * 构建缓存键
     * 
     * @param phoneNumber 手机号
     * @param businessType 业务类型
     * @return 缓存键
     */
    public static String buildCacheKey(String phoneNumber, String businessType) {
        return String.format("SMS:%s:%s", businessType, phoneNumber);
    }
    
    /**
     * 替换模板变量
     * 
     * @param template 模板内容
     * @param params 参数
     * @return 替换后的内容
     */
    public static String replaceTemplateVars(String template, Map<String, String> params) {
        if (template == null || params == null || params.isEmpty()) {
            return template;
        }
        
        String result = template;
        for (Map.Entry<String, String> entry : params.entrySet()) {
            String placeholder = "{" + entry.getKey() + "}";
            result = result.replace(placeholder, entry.getValue());
        }
        
        return result;
    }
    
    /**
     * 计算短信长度和条数
     * 
     * @param content 短信内容
     * @return 长度和条数信息
     */
    public static SmsLengthInfo calculateSmsLength(String content) {
        if (content == null || content.isEmpty()) {
            return new SmsLengthInfo(0, 0);
        }
        
        int length = content.length();
        int count;
        
        // 短信长度计算规则：
        // 纯英文：160个字符为1条，超过160个字符，每153个字符为1条
        // 含中文：70个字符为1条，超过70个字符，每67个字符为1条
        boolean hasChinese = content.matches(".*[\\u4e00-\\u9fa5].*");
        
        if (hasChinese) {
            // 含中文
            if (length <= 70) {
                count = 1;
            } else {
                count = (int) Math.ceil((double) length / 67);
            }
        } else {
            // 纯英文
            if (length <= 160) {
                count = 1;
            } else {
                count = (int) Math.ceil((double) length / 153);
            }
        }
        
        return new SmsLengthInfo(length, count);
    }
    
    /**
     * 验证码缓存实体
     */
    private static class CodeCache {
        private final String code;
        private final long expireTime;
        
        public CodeCache(String code, long expireTime) {
            this.code = code;
            this.expireTime = expireTime;
        }
    }
    
    /**
     * 短信长度信息
     */
    public static class SmsLengthInfo {
        private final int length;
        private final int count;
        
        public SmsLengthInfo(int length, int count) {
            this.length = length;
            this.count = count;
        }
        
        public int getLength() {
            return length;
        }
        
        public int getCount() {
            return count;
        }
        
        @Override
        public String toString() {
            return String.format("短信长度：%d字符，将发送%d条短信", length, count);
        }
    }
    
    /**
     * 格式化手机号（去除空格、+86等）
     */
    public static String formatPhoneNumber(String phoneNumber) {
        if (phoneNumber == null) {
            return null;
        }
        
        // 去除所有空格
        String formatted = phoneNumber.replaceAll("\\s+", "");
        
        // 去除+86或86前缀
        if (formatted.startsWith("+86")) {
            formatted = formatted.substring(3);
        } else if (formatted.startsWith("86") && formatted.length() == 13) {
            formatted = formatted.substring(2);
        }
        
        return formatted;
    }
}