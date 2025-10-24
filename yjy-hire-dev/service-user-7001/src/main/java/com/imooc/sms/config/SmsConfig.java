package com.imooc.sms.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * SMS短信服务配置类
 * 
 * @author Yangjiayu
 * @version 1.0.0
 * @since 2025-09-05
 */
@Configuration
@ConfigurationProperties(prefix = "sms")
public class SmsConfig {
    
    /**
     * 是否启用短信服务
     */
    private boolean enabled = true;
    
    /**
     * 短信服务提供商（LOCAL_CONSOLE, TENCENT, ALIYUN）
     */
    private String provider = "LOCAL_CONSOLE";
    
    /**
     * 是否启用模拟模式（开发环境使用）
     */
    private boolean mockMode = true;
    
    /**
     * 短信签名
     */
    private String signName = "云聘招聘";
    
    /**
     * 每日发送限制（同一手机号）
     */
    private Integer dailyLimit = 10;
    
    /**
     * 验证码有效期（分钟）
     */
    private Integer codeExpireMinutes = 5;
    
    /**
     * 重发间隔（秒）
     */
    private Integer resendIntervalSeconds = 60;
    
    /**
     * 最大重试次数
     */
    private Integer maxRetryCount = 3;
    
    /**
     * 是否记录短信日志
     */
    private boolean logEnabled = true;
    
    /**
     * 是否异步发送
     */
    private boolean asyncSend = false;
    
    /**
     * 腾讯云配置
     */
    private TencentConfig tencent = new TencentConfig();
    
    /**
     * 阿里云配置
     */
    private AliyunConfig aliyun = new AliyunConfig();
    
    /**
     * 控制台输出配置
     */
    private ConsoleConfig console = new ConsoleConfig();
    
    /**
     * 腾讯云短信配置
     */
    public static class TencentConfig {
        private String secretId;
        private String secretKey;
        private String sdkAppId;
        private String region = "ap-guangzhou";
        
        // Getters and Setters
        public String getSecretId() {
            return secretId;
        }
        
        public void setSecretId(String secretId) {
            this.secretId = secretId;
        }
        
        public String getSecretKey() {
            return secretKey;
        }
        
        public void setSecretKey(String secretKey) {
            this.secretKey = secretKey;
        }
        
        public String getSdkAppId() {
            return sdkAppId;
        }
        
        public void setSdkAppId(String sdkAppId) {
            this.sdkAppId = sdkAppId;
        }
        
        public String getRegion() {
            return region;
        }
        
        public void setRegion(String region) {
            this.region = region;
        }
    }
    
    /**
     * 阿里云短信配置
     */
    public static class AliyunConfig {
        private String accessKeyId;
        private String accessKeySecret;
        private String endpoint = "dysmsapi.aliyuncs.com";
        
        // Getters and Setters
        public String getAccessKeyId() {
            return accessKeyId;
        }
        
        public void setAccessKeyId(String accessKeyId) {
            this.accessKeyId = accessKeyId;
        }
        
        public String getAccessKeySecret() {
            return accessKeySecret;
        }
        
        public void setAccessKeySecret(String accessKeySecret) {
            this.accessKeySecret = accessKeySecret;
        }
        
        public String getEndpoint() {
            return endpoint;
        }
        
        public void setEndpoint(String endpoint) {
            this.endpoint = endpoint;
        }
    }
    
    /**
     * 控制台输出配置
     */
    public static class ConsoleConfig {
        /**
         * 是否使用彩色输出
         */
        private boolean colorEnabled = true;
        
        /**
         * 是否显示边框
         */
        private boolean borderEnabled = true;
        
        /**
         * 是否显示时间戳
         */
        private boolean timestampEnabled = true;
        
        /**
         * 输出格式（SIMPLE, DETAILED, JSON）
         */
        private String outputFormat = "DETAILED";
        
        // Getters and Setters
        public boolean isColorEnabled() {
            return colorEnabled;
        }
        
        public void setColorEnabled(boolean colorEnabled) {
            this.colorEnabled = colorEnabled;
        }
        
        public boolean isBorderEnabled() {
            return borderEnabled;
        }
        
        public void setBorderEnabled(boolean borderEnabled) {
            this.borderEnabled = borderEnabled;
        }
        
        public boolean isTimestampEnabled() {
            return timestampEnabled;
        }
        
        public void setTimestampEnabled(boolean timestampEnabled) {
            this.timestampEnabled = timestampEnabled;
        }
        
        public String getOutputFormat() {
            return outputFormat;
        }
        
        public void setOutputFormat(String outputFormat) {
            this.outputFormat = outputFormat;
        }
    }
    
    // Main Config Getters and Setters
    public boolean isEnabled() {
        return enabled;
    }
    
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
    
    public String getProvider() {
        return provider;
    }
    
    public void setProvider(String provider) {
        this.provider = provider;
    }
    
    public boolean isMockMode() {
        return mockMode;
    }
    
    public void setMockMode(boolean mockMode) {
        this.mockMode = mockMode;
    }
    
    public String getSignName() {
        return signName;
    }
    
    public void setSignName(String signName) {
        this.signName = signName;
    }
    
    public Integer getDailyLimit() {
        return dailyLimit;
    }
    
    public void setDailyLimit(Integer dailyLimit) {
        this.dailyLimit = dailyLimit;
    }
    
    public Integer getCodeExpireMinutes() {
        return codeExpireMinutes;
    }
    
    public void setCodeExpireMinutes(Integer codeExpireMinutes) {
        this.codeExpireMinutes = codeExpireMinutes;
    }
    
    public Integer getResendIntervalSeconds() {
        return resendIntervalSeconds;
    }
    
    public void setResendIntervalSeconds(Integer resendIntervalSeconds) {
        this.resendIntervalSeconds = resendIntervalSeconds;
    }
    
    public Integer getMaxRetryCount() {
        return maxRetryCount;
    }
    
    public void setMaxRetryCount(Integer maxRetryCount) {
        this.maxRetryCount = maxRetryCount;
    }
    
    public boolean isLogEnabled() {
        return logEnabled;
    }
    
    public void setLogEnabled(boolean logEnabled) {
        this.logEnabled = logEnabled;
    }
    
    public boolean isAsyncSend() {
        return asyncSend;
    }
    
    public void setAsyncSend(boolean asyncSend) {
        this.asyncSend = asyncSend;
    }
    
    public TencentConfig getTencent() {
        return tencent;
    }
    
    public void setTencent(TencentConfig tencent) {
        this.tencent = tencent;
    }
    
    public AliyunConfig getAliyun() {
        return aliyun;
    }
    
    public void setAliyun(AliyunConfig aliyun) {
        this.aliyun = aliyun;
    }
    
    public ConsoleConfig getConsole() {
        return console;
    }
    
    public void setConsole(ConsoleConfig console) {
        this.console = console;
    }
}