package com.imooc.sms.enums;

/**
 * 短信模板枚举类
 * 定义系统中所有短信模板的类型和配置
 * 
 * @author Yangjiayu
 * @version 1.0.0
 * @since 2025-09-05
 */
public enum SmsTemplateEnum {
    
    /**
     * 用户注册验证码
     */
    USER_REGISTER("SMS_USER_REGISTER", "用户注册验证码", 
        "您正在注册账号，验证码：{code}，5分钟内有效，请勿泄露给他人。", 
        SmsBusinessType.VERIFICATION),
    
    /**
     * 用户登录验证码
     */
    USER_LOGIN("SMS_USER_LOGIN", "用户登录验证码", 
        "您正在登录，验证码：{code}，5分钟内有效，请勿泄露给他人。", 
        SmsBusinessType.VERIFICATION),
    
    /**
     * 密码重置验证码
     */
    PASSWORD_RESET("SMS_PASSWORD_RESET", "密码重置验证码", 
        "您正在重置密码，验证码：{code}，5分钟内有效，请勿泄露给他人。", 
        SmsBusinessType.VERIFICATION),
    
    /**
     * 手机号变更验证码
     */
    PHONE_CHANGE("SMS_PHONE_CHANGE", "手机号变更验证码", 
        "您正在变更手机号，验证码：{code}，5分钟内有效，请勿泄露给他人。", 
        SmsBusinessType.VERIFICATION),
    
    /**
     * 面试邀请通知
     */
    INTERVIEW_INVITE("SMS_INTERVIEW_INVITE", "面试邀请通知", 
        "尊敬的{name}，您有一个面试邀请，面试时间：{time}，公司：{company}，地址：{address}，请准时参加。", 
        SmsBusinessType.NOTIFICATION),
    
    /**
     * 面试提醒
     */
    INTERVIEW_REMINDER("SMS_INTERVIEW_REMINDER", "面试提醒", 
        "尊敬的{name}，您明天{time}有一场面试，公司：{company}，请做好准备。", 
        SmsBusinessType.NOTIFICATION),
    
    /**
     * 简历被查看通知
     */
    RESUME_VIEW("SMS_RESUME_VIEW", "简历被查看通知", 
        "您的简历被{company}公司查看了，请登录平台查看详情。", 
        SmsBusinessType.NOTIFICATION),
    
    /**
     * 职位推荐通知
     */
    JOB_RECOMMEND("SMS_JOB_RECOMMEND", "职位推荐通知", 
        "为您推荐新职位：{jobTitle}，薪资：{salary}，公司：{company}，点击查看详情。", 
        SmsBusinessType.MARKETING),
    
    /**
     * 简历投递成功通知
     */
    RESUME_DELIVERY_SUCCESS("SMS_RESUME_DELIVERY", "简历投递成功", 
        "您的简历已成功投递至{company}的{position}职位，请耐心等待回复。", 
        SmsBusinessType.NOTIFICATION),
    
    /**
     * 面试结果通知
     */
    INTERVIEW_RESULT("SMS_INTERVIEW_RESULT", "面试结果通知", 
        "尊敬的{name}，您在{company}的面试{result}，详情请登录平台查看。", 
        SmsBusinessType.NOTIFICATION),
    
    /**
     * 账户安全提醒
     */
    SECURITY_ALERT("SMS_SECURITY_ALERT", "账户安全提醒", 
        "您的账户于{time}在{location}登录，如非本人操作，请及时修改密码。", 
        SmsBusinessType.SECURITY),
    
    /**
     * 系统维护通知
     */
    SYSTEM_MAINTENANCE("SMS_SYSTEM_MAINTENANCE", "系统维护通知", 
        "系统将于{startTime}至{endTime}进行维护升级，期间服务暂停，给您带来不便敬请谅解。", 
        SmsBusinessType.SYSTEM);
    
    /**
     * 模板编码
     */
    private final String templateCode;
    
    /**
     * 模板名称
     */
    private final String templateName;
    
    /**
     * 模板内容
     */
    private final String templateContent;
    
    /**
     * 业务类型
     */
    private final SmsBusinessType businessType;
    
    SmsTemplateEnum(String templateCode, String templateName, String templateContent, SmsBusinessType businessType) {
        this.templateCode = templateCode;
        this.templateName = templateName;
        this.templateContent = templateContent;
        this.businessType = businessType;
    }
    
    /**
     * 根据模板编码获取枚举
     */
    public static SmsTemplateEnum getByCode(String templateCode) {
        for (SmsTemplateEnum template : values()) {
            if (template.getTemplateCode().equals(templateCode)) {
                return template;
            }
        }
        return null;
    }
    
    /**
     * 根据业务类型获取所有模板
     */
    public static SmsTemplateEnum[] getByBusinessType(SmsBusinessType businessType) {
        return java.util.Arrays.stream(values())
            .filter(template -> template.getBusinessType() == businessType)
            .toArray(SmsTemplateEnum[]::new);
    }
    
    // Getters
    public String getTemplateCode() {
        return templateCode;
    }
    
    public String getTemplateName() {
        return templateName;
    }
    
    public String getTemplateContent() {
        return templateContent;
    }
    
    public SmsBusinessType getBusinessType() {
        return businessType;
    }
}