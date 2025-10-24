package com.imooc.sms.enums;

/**
 * 短信业务类型枚举
 * 
 * @author Yangjiayu
 * @version 1.0.0
 * @since 2025-09-05
 */
public enum SmsBusinessType {
    
    /**
     * 验证码类
     */
    VERIFICATION("VERIFICATION", "验证码", 1),
    
    /**
     * 通知类
     */
    NOTIFICATION("NOTIFICATION", "通知", 2),
    
    /**
     * 营销类
     */
    MARKETING("MARKETING", "营销", 3),
    
    /**
     * 安全类
     */
    SECURITY("SECURITY", "安全", 4),
    
    /**
     * 系统类
     */
    SYSTEM("SYSTEM", "系统", 5);
    
    /**
     * 类型编码
     */
    private final String code;
    
    /**
     * 类型名称
     */
    private final String name;
    
    /**
     * 优先级（数字越小优先级越高）
     */
    private final Integer priority;
    
    SmsBusinessType(String code, String name, Integer priority) {
        this.code = code;
        this.name = name;
        this.priority = priority;
    }
    
    /**
     * 根据编码获取枚举
     */
    public static SmsBusinessType getByCode(String code) {
        for (SmsBusinessType type : values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }
    
    // Getters
    public String getCode() {
        return code;
    }
    
    public String getName() {
        return name;
    }
    
    public Integer getPriority() {
        return priority;
    }
}