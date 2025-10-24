package com.imooc.controller;
import com.imooc.grace.result.GraceJSONResult;
import com.imooc.sms.model.SmsRequest;
import com.imooc.sms.model.SmsResponse;
import com.imooc.sms.service.SmsService;
import com.imooc.sms.utils.SmsUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
/**
 * 短信服务测试控制器
 *
 * @author Yangjiayu
 * @version 1.0.0
 * @since 2025-09-05
 */
@RestController
@RequestMapping("/api/sms")
public class SmsController {
    @Autowired(required = false)
    private SmsService smsService;
    /**
     * 发送验证码
     */
    @PostMapping("/sendCode")
    public GraceJSONResult sendVerificationCode(
            @RequestParam String phoneNumber,
            @RequestParam(required = false, defaultValue = "LOGIN") String type) {
        // 验证手机号格式
        if (!SmsUtils.validatePhoneNumber(phoneNumber)) {
            return GraceJSONResult.errorCustom(400, "手机号码格式不正确");
        }
        // 生成6位验证码
        String code = SmsUtils.generateCode();
        // 保存验证码到缓存（5分钟有效期）
        String cacheKey = SmsUtils.buildCacheKey(phoneNumber, type);
        SmsUtils.saveCode(cacheKey, code, 5);
        // 发送短信
        SmsResponse response = smsService.sendVerificationCode(phoneNumber, code);
        if (response.getSuccess()) {
            Map<String, Object> result = new HashMap<>();
            result.put("messageId", response.getMessageId());
            result.put("message", "验证码发送成功");
            // 开发环境返回验证码，生产环境应删除此行
            result.put("code", code);
            return GraceJSONResult.ok(result);
        } else {
            return GraceJSONResult.errorCustom(500, "验证码发送失败：" + response.getMessage());
        }
    }
    /**
     * 验证验证码
     */
    
    @PostMapping("/verifyCode")
    public GraceJSONResult verifyCode(
            
            @RequestParam String phoneNumber,
            
            @RequestParam String code,
            
            @RequestParam(required = false, defaultValue = "LOGIN") String type) {
        String cacheKey = SmsUtils.buildCacheKey(phoneNumber, type);
        boolean verified = SmsUtils.verifyCode(cacheKey, code);
        if (verified) {
            return GraceJSONResult.ok("验证码验证成功");
        } else {
            return GraceJSONResult.errorCustom(400, "验证码错误或已过期");
        }
    }
    /**
     * 发送通知短信
     */
    
    @PostMapping("/sendNotification")
    public GraceJSONResult sendNotification(
            
            @RequestParam String phoneNumber,
            
            @RequestParam String templateCode,
            
            @RequestBody(required = false) Map<String, String> params) {
        if (!SmsUtils.validatePhoneNumber(phoneNumber)) {
            return GraceJSONResult.errorCustom(400, "手机号码格式不正确");
        }
        SmsResponse response = smsService.sendNotification(phoneNumber, templateCode, params);
        if (response.getSuccess()) {
            Map<String, Object> result = new HashMap<>();
            result.put("messageId", response.getMessageId());
            result.put("message", "通知发送成功");
            return GraceJSONResult.ok(result);
        } else {
            return GraceJSONResult.errorCustom(500, "通知发送失败：" + response.getMessage());
        }
    }
    /**
     * 批量发送短信
     */
    
    @PostMapping("/sendBatch")
    public GraceJSONResult sendBatch(
            
            @RequestParam String phoneNumbers,
            
            @RequestParam String templateCode,
            
            @RequestBody(required = false) Map<String, String> params) {
        String[] phones = phoneNumbers.split(",");
        // 验证所有手机号
        for (String phone : phones) {
            if (!SmsUtils.validatePhoneNumber(phone.trim())) {
                return GraceJSONResult.errorCustom(400, "手机号码格式不正确：" + phone);
            }
        }
        SmsResponse response = smsService.sendBatch(phones, templateCode, params);
        Map<String, Object> result = new HashMap<>();
        result.put("messageId", response.getMessageId());
        result.put("successCount", response.getSuccessCount());
        result.put("failureCount", response.getFailureCount());
        result.put("message", response.getMessage());
        return GraceJSONResult.ok(result);
    }
    /**
     * 查询短信发送记录
     */
    
    @GetMapping("/query/{messageId}")
    public GraceJSONResult queryMessage(
            
            @PathVariable String messageId) {
        SmsResponse response = smsService.queryMessage(messageId);
        if (response.getSuccess()) {
            return GraceJSONResult.ok(response);
        } else {
            return GraceJSONResult.errorCustom(404, "短信记录不存在");
        }
    }
    /**
     * 测试面试邀请短信
     */
    
    @PostMapping("/test/interview")
    public GraceJSONResult testInterviewSms(
            
            @RequestParam String phoneNumber) {
        if (!SmsUtils.validatePhoneNumber(phoneNumber)) {
            return GraceJSONResult.errorCustom(400, "手机号码格式不正确");
        }
        Map<String, String> params = new HashMap<>();
        params.put("name", "张三");
        params.put("time", "2025年9月10日 14:00");
        params.put("company", "云聘科技有限公司");
        params.put("address", "北京市朝阳区望京SOHO T3 15层");
        SmsResponse response = smsService.sendNotification(phoneNumber, "SMS_INTERVIEW_INVITE", params);
        if (response.getSuccess()) {
            return GraceJSONResult.ok("面试邀请短信发送成功，消息ID：" + response.getMessageId());
        } else {
            return GraceJSONResult.errorCustom(500, "发送失败：" + response.getMessage());
        }
    }
    /**
     * 测试简历投递成功通知
     */
    
    @PostMapping("/test/resumeDelivery")
    public GraceJSONResult testResumeDeliverySms(
            
            @RequestParam String phoneNumber) {
        if (!SmsUtils.validatePhoneNumber(phoneNumber)) {
            return GraceJSONResult.errorCustom(400, "手机号码格式不正确");
        }
        Map<String, String> params = new HashMap<>();
        params.put("company", "腾讯科技");
        params.put("position", "高级Java工程师");
        SmsResponse response = smsService.sendNotification(phoneNumber, "SMS_RESUME_DELIVERY", params);
        if (response.getSuccess()) {
            return GraceJSONResult.ok("简历投递通知发送成功，消息ID：" + response.getMessageId());
        } else {
            return GraceJSONResult.errorCustom(500, "发送失败：" + response.getMessage());
        }
    }
    /**
     * 获取短信服务状态
     */
    
    @GetMapping("/status")
    public GraceJSONResult getServiceStatus() {
        Map<String, Object> status = new HashMap<>();
        status.put("provider", "LOCAL_CONSOLE");
        status.put("enabled", true);
        status.put("mockMode", true);
        status.put("signName", "【云聘招聘】");
        status.put("description", "本地控制台模拟短信服务，所有短信将打印到控制台");
        return GraceJSONResult.ok(status);
    }
}