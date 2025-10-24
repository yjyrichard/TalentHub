package com.imooc.sms.service;

import com.imooc.sms.model.SmsRequest;
import com.imooc.sms.model.SmsResponse;

import java.util.Map;

/**
 * SMS短信服务接口定义
 * 
 * @author Enterprise Development Team
 * @version 1.0.0
 * @since 2025-09-05
 */
public interface SmsService {
    
    /**
     * 发送短信验证码
     * 
     * @param phoneNumber 手机号码
     * @param code 验证码
     * @return 发送结果
     */
    SmsResponse sendVerificationCode(String phoneNumber, String code);
    
    /**
     * 发送通知短信
     * 
     * @param phoneNumber 手机号码
     * @param templateCode 模板编码
     * @param params 模板参数
     * @return 发送结果
     */
    SmsResponse sendNotification(String phoneNumber, String templateCode, Map<String, String> params);
    
    /**
     * 批量发送短信
     * 
     * @param phoneNumbers 手机号码数组
     * @param templateCode 模板编码
     * @param params 模板参数
     * @return 发送结果
     */
    SmsResponse sendBatch(String[] phoneNumbers, String templateCode, Map<String, String> params);
    
    /**
     * 发送自定义短信
     * 
     * @param request 短信请求对象
     * @return 发送结果
     */
    SmsResponse send(SmsRequest request);
    
    /**
     * 查询短信发送记录
     * 
     * @param messageId 短信ID
     * @return 短信记录
     */
    SmsResponse queryMessage(String messageId);
}