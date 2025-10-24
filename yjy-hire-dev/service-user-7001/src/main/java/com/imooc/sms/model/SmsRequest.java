package com.imooc.sms.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * 短信发送请求对象
 * 
 * @author Yangjiayu
 * @version 1.0.0
 * @since 2025-09-05
 */
public class SmsRequest implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 手机号码（支持单个或多个，多个用逗号分隔）
     */
    private String phoneNumbers;
    
    /**
     * 短信模板编码
     */
    private String templateCode;
    
    /**
     * 短信内容（当不使用模板时直接设置内容）
     */
    private String content;
    
    /**
     * 模板参数
     */
    private Map<String, String> templateParams;
    
    /**
     * 短信签名
     */
    private String signName;
    
    /**
     * 业务类型
     */
    private String businessType;
    
    /**
     * 发送时间（定时发送）
     */
    private LocalDateTime sendTime;
    
    /**
     * 扩展码
     */
    private String extendCode;
    
    /**
     * 请求ID（用于幂等性控制）
     */
    private String requestId;
    
    /**
     * 用户ID（关联用户）
     */
    private Long userId;
    
    /**
     * 优先级（1-5，数字越大优先级越高）
     */
    private Integer priority = 3;
    
    public SmsRequest() {
        this.sendTime = LocalDateTime.now();
        this.requestId = generateRequestId();
    }
    
    public SmsRequest(String phoneNumbers, String content) {
        this();
        this.phoneNumbers = phoneNumbers;
        this.content = content;
    }
    
    public SmsRequest(String phoneNumbers, String templateCode, Map<String, String> templateParams) {
        this();
        this.phoneNumbers = phoneNumbers;
        this.templateCode = templateCode;
        this.templateParams = templateParams;
    }
    
    private String generateRequestId() {
        return "SMS_" + System.currentTimeMillis() + "_" + (int)(Math.random() * 10000);
    }

    // Getters and Setters
    public String getPhoneNumbers() {
        return phoneNumbers;
    }

    public void setPhoneNumbers(String phoneNumbers) {
        this.phoneNumbers = phoneNumbers;
    }

    public String getTemplateCode() {
        return templateCode;
    }

    public void setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Map<String, String> getTemplateParams() {
        return templateParams;
    }

    public void setTemplateParams(Map<String, String> templateParams) {
        this.templateParams = templateParams;
    }

    public String getSignName() {
        return signName;
    }

    public void setSignName(String signName) {
        this.signName = signName;
    }

    public String getBusinessType() {
        return businessType;
    }

    public void setBusinessType(String businessType) {
        this.businessType = businessType;
    }

    public LocalDateTime getSendTime() {
        return sendTime;
    }

    public void setSendTime(LocalDateTime sendTime) {
        this.sendTime = sendTime;
    }

    public String getExtendCode() {
        return extendCode;
    }

    public void setExtendCode(String extendCode) {
        this.extendCode = extendCode;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Integer getPriority() {
        return priority;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }

    @Override
    public String toString() {
        return "SmsRequest{" +
                "phoneNumbers='" + phoneNumbers + '\'' +
                ", templateCode='" + templateCode + '\'' +
                ", content='" + content + '\'' +
                ", templateParams=" + templateParams +
                ", signName='" + signName + '\'' +
                ", businessType='" + businessType + '\'' +
                ", sendTime=" + sendTime +
                ", requestId='" + requestId + '\'' +
                ", priority=" + priority +
                '}';
    }
}