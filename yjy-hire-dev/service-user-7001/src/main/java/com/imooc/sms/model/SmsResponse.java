package com.imooc.sms.model;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 短信发送响应对象
 * 
 * @author Enterprise Development Team
 * @version 1.0.0
 * @since 2025-09-05
 */
public class SmsResponse implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 响应状态码
     */
    private String code;
    
    /**
     * 响应消息
     */
    private String message;
    
    /**
     * 短信发送ID（用于查询发送状态）
     */
    private String messageId;
    
    /**
     * 请求ID
     */
    private String requestId;
    
    /**
     * 发送时间
     */
    private LocalDateTime sendTime;
    
    /**
     * 是否成功
     */
    private Boolean success;
    
    /**
     * 发送成功的手机号数量
     */
    private Integer successCount;
    
    /**
     * 发送失败的手机号数量
     */
    private Integer failureCount;
    
    /**
     * 费用（单位：分）
     */
    private Long fee;
    
    /**
     * 服务商响应原始数据
     */
    private String providerResponse;
    
    /**
     * 错误详情
     */
    private String errorDetail;
    
    public SmsResponse() {
        this.sendTime = LocalDateTime.now();
    }
    
    public static SmsResponse success(String messageId) {
        SmsResponse response = new SmsResponse();
        response.setSuccess(true);
        response.setCode("SUCCESS");
        response.setMessage("短信发送成功");
        response.setMessageId(messageId);
        response.setSuccessCount(1);
        response.setFailureCount(0);
        return response;
    }
    
    public static SmsResponse failure(String code, String message) {
        SmsResponse response = new SmsResponse();
        response.setSuccess(false);
        response.setCode(code);
        response.setMessage(message);
        response.setSuccessCount(0);
        response.setFailureCount(1);
        return response;
    }

    // Getters and Setters
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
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

    public LocalDateTime getSendTime() {
        return sendTime;
    }

    public void setSendTime(LocalDateTime sendTime) {
        this.sendTime = sendTime;
    }

    public Boolean getSuccess() {
        return success;
    }

    public void setSuccess(Boolean success) {
        this.success = success;
    }

    public Integer getSuccessCount() {
        return successCount;
    }

    public void setSuccessCount(Integer successCount) {
        this.successCount = successCount;
    }

    public Integer getFailureCount() {
        return failureCount;
    }

    public void setFailureCount(Integer failureCount) {
        this.failureCount = failureCount;
    }

    public Long getFee() {
        return fee;
    }

    public void setFee(Long fee) {
        this.fee = fee;
    }

    public String getProviderResponse() {
        return providerResponse;
    }

    public void setProviderResponse(String providerResponse) {
        this.providerResponse = providerResponse;
    }

    public String getErrorDetail() {
        return errorDetail;
    }

    public void setErrorDetail(String errorDetail) {
        this.errorDetail = errorDetail;
    }

    @Override
    public String toString() {
        return "SmsResponse{" +
                "code='" + code + '\'' +
                ", message='" + message + '\'' +
                ", messageId='" + messageId + '\'' +
                ", requestId='" + requestId + '\'' +
                ", sendTime=" + sendTime +
                ", success=" + success +
                ", successCount=" + successCount +
                ", failureCount=" + failureCount +
                '}';
    }
}