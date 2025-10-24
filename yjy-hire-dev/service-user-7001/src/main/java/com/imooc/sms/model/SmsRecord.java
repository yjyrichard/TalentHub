package com.imooc.sms.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 短信发送记录实体类
 * 用于记录短信发送的详细信息，便于追踪和审计
 * 
 * @author Yangjiayu
 * @version 1.0.0
 * @since 2025-09-05
 */
public class SmsRecord implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 记录ID（主键）
     */
    private Long id;
    
    /**
     * 短信消息ID（唯一标识）
     */
    private String messageId;
    
    /**
     * 请求ID（用于幂等性控制）
     */
    private String requestId;
    
    /**
     * 手机号码
     */
    private String phoneNumber;
    
    /**
     * 短信内容
     */
    private String content;
    
    /**
     * 短信模板编码
     */
    private String templateCode;
    
    /**
     * 模板参数（JSON格式）
     */
    private String templateParams;
    
    /**
     * 短信签名
     */
    private String signName;
    
    /**
     * 业务类型
     */
    private String businessType;
    
    /**
     * 发送状态（PENDING-待发送, SENDING-发送中, SUCCESS-成功, FAILED-失败）
     */
    private String status;
    
    /**
     * 发送时间
     */
    private LocalDateTime sendTime;
    
    /**
     * 接收时间（运营商接收时间）
     */
    private LocalDateTime receiveTime;
    
    /**
     * 用户ID（关联用户）
     */
    private Long userId;
    
    /**
     * 用户名
     */
    private String username;
    
    /**
     * 服务商名称（如：腾讯云、阿里云、本地模拟）
     */
    private String provider;
    
    /**
     * 服务商响应码
     */
    private String providerCode;
    
    /**
     * 服务商响应消息
     */
    private String providerMessage;
    
    /**
     * 错误码
     */
    private String errorCode;
    
    /**
     * 错误消息
     */
    private String errorMessage;
    
    /**
     * 重试次数
     */
    private Integer retryCount;
    
    /**
     * 最大重试次数
     */
    private Integer maxRetryCount;
    
    /**
     * 下次重试时间
     */
    private LocalDateTime nextRetryTime;
    
    /**
     * 费用（单位：分）
     */
    private Long fee;
    
    /**
     * 费用币种
     */
    private String currency;
    
    /**
     * IP地址
     */
    private String ipAddress;
    
    /**
     * 用户代理
     */
    private String userAgent;
    
    /**
     * 设备ID
     */
    private String deviceId;
    
    /**
     * 平台（PC、Mobile、API）
     */
    private String platform;
    
    /**
     * 优先级（1-5，数字越大优先级越高）
     */
    private Integer priority;
    
    /**
     * 是否已读（用于通知类短信）
     */
    private Boolean isRead;
    
    /**
     * 阅读时间
     */
    private LocalDateTime readTime;
    
    /**
     * 是否删除
     */
    private Boolean isDeleted;
    
    /**
     * 备注
     */
    private String remark;
    
    /**
     * 扩展字段（JSON格式，用于存储额外信息）
     */
    private String extData;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
    
    /**
     * 创建人
     */
    private String createBy;
    
    /**
     * 更新人
     */
    private String updateBy;
    
    public SmsRecord() {
        this.createTime = LocalDateTime.now();
        this.updateTime = LocalDateTime.now();
        this.retryCount = 0;
        this.maxRetryCount = 3;
        this.isRead = false;
        this.isDeleted = false;
        this.priority = 3;
        this.currency = "CNY";
        this.provider = "LOCAL_CONSOLE";
    }
    
    // 便捷构造方法
    public SmsRecord(String messageId, String phoneNumber, String content) {
        this();
        this.messageId = messageId;
        this.phoneNumber = phoneNumber;
        this.content = content;
        this.status = "PENDING";
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getMessageId() {
        return messageId;
    }
    
    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }
    
    public String getRequestId() {
        return requestId;
    }
    
    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    public String getTemplateCode() {
        return templateCode;
    }
    
    public void setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
    }
    
    public String getTemplateParams() {
        return templateParams;
    }
    
    public void setTemplateParams(String templateParams) {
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
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public LocalDateTime getSendTime() {
        return sendTime;
    }
    
    public void setSendTime(LocalDateTime sendTime) {
        this.sendTime = sendTime;
    }
    
    public LocalDateTime getReceiveTime() {
        return receiveTime;
    }
    
    public void setReceiveTime(LocalDateTime receiveTime) {
        this.receiveTime = receiveTime;
    }
    
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getProvider() {
        return provider;
    }
    
    public void setProvider(String provider) {
        this.provider = provider;
    }
    
    public String getProviderCode() {
        return providerCode;
    }
    
    public void setProviderCode(String providerCode) {
        this.providerCode = providerCode;
    }
    
    public String getProviderMessage() {
        return providerMessage;
    }
    
    public void setProviderMessage(String providerMessage) {
        this.providerMessage = providerMessage;
    }
    
    public String getErrorCode() {
        return errorCode;
    }
    
    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }
    
    public String getErrorMessage() {
        return errorMessage;
    }
    
    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
    
    public Integer getRetryCount() {
        return retryCount;
    }
    
    public void setRetryCount(Integer retryCount) {
        this.retryCount = retryCount;
    }
    
    public Integer getMaxRetryCount() {
        return maxRetryCount;
    }
    
    public void setMaxRetryCount(Integer maxRetryCount) {
        this.maxRetryCount = maxRetryCount;
    }
    
    public LocalDateTime getNextRetryTime() {
        return nextRetryTime;
    }
    
    public void setNextRetryTime(LocalDateTime nextRetryTime) {
        this.nextRetryTime = nextRetryTime;
    }
    
    public Long getFee() {
        return fee;
    }
    
    public void setFee(Long fee) {
        this.fee = fee;
    }
    
    public String getCurrency() {
        return currency;
    }
    
    public void setCurrency(String currency) {
        this.currency = currency;
    }
    
    public String getIpAddress() {
        return ipAddress;
    }
    
    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }
    
    public String getUserAgent() {
        return userAgent;
    }
    
    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }
    
    public String getDeviceId() {
        return deviceId;
    }
    
    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }
    
    public String getPlatform() {
        return platform;
    }
    
    public void setPlatform(String platform) {
        this.platform = platform;
    }
    
    public Integer getPriority() {
        return priority;
    }
    
    public void setPriority(Integer priority) {
        this.priority = priority;
    }
    
    public Boolean getIsRead() {
        return isRead;
    }
    
    public void setIsRead(Boolean isRead) {
        this.isRead = isRead;
    }
    
    public LocalDateTime getReadTime() {
        return readTime;
    }
    
    public void setReadTime(LocalDateTime readTime) {
        this.readTime = readTime;
    }
    
    public Boolean getIsDeleted() {
        return isDeleted;
    }
    
    public void setIsDeleted(Boolean isDeleted) {
        this.isDeleted = isDeleted;
    }
    
    public String getRemark() {
        return remark;
    }
    
    public void setRemark(String remark) {
        this.remark = remark;
    }
    
    public String getExtData() {
        return extData;
    }
    
    public void setExtData(String extData) {
        this.extData = extData;
    }
    
    public LocalDateTime getCreateTime() {
        return createTime;
    }
    
    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }
    
    public LocalDateTime getUpdateTime() {
        return updateTime;
    }
    
    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }
    
    public String getCreateBy() {
        return createBy;
    }
    
    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }
    
    public String getUpdateBy() {
        return updateBy;
    }
    
    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy;
    }
    
    @Override
    public String toString() {
        return "SmsRecord{" +
                "id=" + id +
                ", messageId='" + messageId + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", status='" + status + '\'' +
                ", sendTime=" + sendTime +
                ", provider='" + provider + '\'' +
                ", businessType='" + businessType + '\'' +
                ", retryCount=" + retryCount +
                '}';
    }
}