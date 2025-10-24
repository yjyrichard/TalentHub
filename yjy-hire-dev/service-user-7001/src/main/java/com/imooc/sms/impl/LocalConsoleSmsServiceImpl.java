package com.imooc.sms.impl;

import com.imooc.sms.model.SmsRequest;
import com.imooc.sms.model.SmsResponse;
import com.imooc.sms.service.SmsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/**
 * 本地控制台短信服务实现类
 * 用于开发环境模拟短信发送，实际内容输出到控制台
 * 
 * @author Yangjiayu
 * @version 1.0.0
 * @since 2025-09-05
 */
@Service("localConsoleSmsService")
public class LocalConsoleSmsServiceImpl implements SmsService {
    
    private static final Logger logger = LoggerFactory.getLogger(LocalConsoleSmsServiceImpl.class);
    
    private static final String SMS_SIGN = "【云聘招聘】";
    private static final Pattern PHONE_PATTERN = Pattern.compile("^1[3-9]\\d{9}$");
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    /**
     * 模拟短信存储（生产环境应使用数据库）
     */
    private final Map<String, SmsRecord> smsRecordStorage = new ConcurrentHashMap<>();
    
    @Override
    public SmsResponse sendVerificationCode(String phoneNumber, String code) {
        logger.info("======================");
        logger.info("【短信服务】发送验证码短信（本地模拟）");
        logger.info("======================");
        
        if (!validatePhoneNumber(phoneNumber)) {
            logger.error("手机号码格式错误: {}", phoneNumber);
            return SmsResponse.failure("INVALID_PHONE", "手机号码格式错误");
        }
        
        String messageId = generateMessageId();
        String content = String.format("%s您的验证码是：%s，5分钟内有效，请勿泄露给他人。", SMS_SIGN, code);
        
        printSmsToConsole(phoneNumber, content, messageId, "VERIFICATION");
        
        SmsRecord record = new SmsRecord(messageId, phoneNumber, content, "VERIFICATION");
        smsRecordStorage.put(messageId, record);
        
        SmsResponse response = SmsResponse.success(messageId);
        response.setRequestId(UUID.randomUUID().toString());
        
        logger.info("短信发送成功 | MessageId: {} | Status: SUCCESS", messageId);
        logger.info("================");
        
        return response;
    }
    
    @Override
    public SmsResponse sendNotification(String phoneNumber, String templateCode, Map<String, String> params) {
        logger.info("==================");
        logger.info("【短信服务】发送通知短信（本地模拟）");
        logger.info("================");
        
        if (!validatePhoneNumber(phoneNumber)) {
            logger.error("手机号码格式错误: {}", phoneNumber);
            return SmsResponse.failure("INVALID_PHONE", "手机号码格式错误");
        }
        
        String messageId = generateMessageId();
        String content = buildContentFromTemplate(templateCode, params);
        
        printSmsToConsole(phoneNumber, content, messageId, "NOTIFICATION");
        
        SmsRecord record = new SmsRecord(messageId, phoneNumber, content, "NOTIFICATION");
        smsRecordStorage.put(messageId, record);
        
        SmsResponse response = SmsResponse.success(messageId);
        response.setRequestId(UUID.randomUUID().toString());
        
        logger.info("短信发送成功 | MessageId: {} | Template: {}", messageId, templateCode);
        logger.info("================");
        
        return response;
    }
    
    @Override
    public SmsResponse sendBatch(String[] phoneNumbers, String templateCode, Map<String, String> params) {
        logger.info("================");
        logger.info("【短信服务】批量发送短信（本地模拟）");
        logger.info("================");
        
        int successCount = 0;
        int failureCount = 0;
        String messageId = generateMessageId();
        String content = buildContentFromTemplate(templateCode, params);
        
        for (String phoneNumber : phoneNumbers) {
            if (validatePhoneNumber(phoneNumber)) {
                printSmsToConsole(phoneNumber, content, messageId, "BATCH");
                successCount++;
            } else {
                logger.error("跳过无效手机号: {}", phoneNumber);
                failureCount++;
            }
        }
        
        SmsResponse response = new SmsResponse();
        response.setSuccess(successCount > 0);
        response.setCode(successCount > 0 ? "SUCCESS" : "ALL_FAILED");
        response.setMessage(String.format("批量发送完成：成功%d条，失败%d条", successCount, failureCount));
        response.setMessageId(messageId);
        response.setSuccessCount(successCount);
        response.setFailureCount(failureCount);
        response.setRequestId(UUID.randomUUID().toString());
        
        logger.info("批量发送完成 | 成功: {} | 失败: {}", successCount, failureCount);
        logger.info("================");
        
        return response;
    }
    
    @Override
    public SmsResponse send(SmsRequest request) {
        logger.info("================");
        logger.info("【短信服务】自定义短信发送（本地模拟）");
        logger.info("================");
        
        if (request == null || request.getPhoneNumbers() == null) {
            return SmsResponse.failure("INVALID_REQUEST", "请求参数无效");
        }
        
        String[] phoneArray = request.getPhoneNumbers().split(",");
        
        if (phoneArray.length > 1) {
            return sendBatch(phoneArray, request.getTemplateCode(), request.getTemplateParams());
        }
        
        String phoneNumber = phoneArray[0].trim();
        if (!validatePhoneNumber(phoneNumber)) {
            logger.error("手机号码格式错误: {}", phoneNumber);
            return SmsResponse.failure("INVALID_PHONE", "手机号码格式错误");
        }
        
        String messageId = generateMessageId();
        String content = request.getContent() != null ? 
            request.getContent() : 
            buildContentFromTemplate(request.getTemplateCode(), request.getTemplateParams());
        
        printSmsToConsole(phoneNumber, content, messageId, request.getBusinessType());
        
        SmsRecord record = new SmsRecord(messageId, phoneNumber, content, request.getBusinessType());
        record.setUserId(request.getUserId());
        record.setPriority(request.getPriority());
        smsRecordStorage.put(messageId, record);
        
        SmsResponse response = SmsResponse.success(messageId);
        response.setRequestId(request.getRequestId());
        
        logger.info("短信发送成功 | MessageId: {} | RequestId: {}", messageId, request.getRequestId());
        logger.info("================");
        
        return response;
    }
    
    @Override
    public SmsResponse queryMessage(String messageId) {
        logger.info("查询短信记录: {}", messageId);
        
        SmsRecord record = smsRecordStorage.get(messageId);
        if (record == null) {
            return SmsResponse.failure("NOT_FOUND", "短信记录不存在");
        }
        
        SmsResponse response = SmsResponse.success(messageId);
        response.setMessage("查询成功：" + record.getStatus());
        response.setSendTime(record.getSendTime());
        
        logger.info("短信记录查询成功 | Status: {} | Phone: {}", record.getStatus(), record.getPhoneNumber());
        
        return response;
    }
    
    /**
     * 验证手机号码格式
     */
    private boolean validatePhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            return false;
        }
        return PHONE_PATTERN.matcher(phoneNumber.trim()).matches();
    }
    
    /**
     * 生成短信ID
     */
    private String generateMessageId() {
        return "MSG_" + System.currentTimeMillis() + "_" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
    
    /**
     * 根据模板构建短信内容
     */
    private String buildContentFromTemplate(String templateCode, Map<String, String> params) {
        StringBuilder content = new StringBuilder(SMS_SIGN);
        
        if (templateCode == null) {
            content.append("这是一条测试短信");
            return content.toString();
        }
        
        switch (templateCode) {
            case "SMS_INTERVIEW_INVITE":
                content.append(String.format("尊敬的%s，您有一个面试邀请，面试时间：%s，公司：%s，请准时参加。",
                    params.getOrDefault("name", "用户"),
                    params.getOrDefault("time", "待定"),
                    params.getOrDefault("company", "待定")));
                break;
            case "SMS_RESUME_VIEW":
                content.append(String.format("您的简历被%s公司查看了，请登录平台查看详情。",
                    params.getOrDefault("company", "某")));
                break;
            case "SMS_JOB_RECOMMEND":
                content.append(String.format("为您推荐新职位：%s，薪资：%s，点击查看详情。",
                    params.getOrDefault("jobTitle", "待定"),
                    params.getOrDefault("salary", "面议")));
                break;
            default:
                content.append("通知短信：");
                if (params != null) {
                    params.forEach((key, value) -> content.append(key).append("=").append(value).append(" "));
                }
        }
        
        return content.toString();
    }
    
    /**
     * 打印短信到控制台（模拟发送）
     */
    private void printSmsToConsole(String phoneNumber, String content, String messageId, String type) {
        System.out.println("\n");
        System.out.println("┌" + "─--------------------------------------" + "┐");
        System.out.println("│" + centerText("短信发送模拟器", 78) + "│");
        System.out.println("├" + "─--------------------------------------" + "┤");
        System.out.println(String.format("│ %-16s: %-57s │", "短信ID", messageId));
        System.out.println(String.format("│ %-16s: %-57s │", "接收号码", phoneNumber));
        System.out.println(String.format("│ %-16s: %-57s │", "短信类型", type != null ? type : "NORMAL"));
        System.out.println(String.format("│ %-16s: %-57s │", "发送时间", LocalDateTime.now().format(DATE_FORMATTER)));
        System.out.println(String.format("│ %-16s: %-57s │", "发送状态", "SUCCESS"));
        System.out.println("├" + "─--------------------------------------" + "┤");
        System.out.println("│ 短信内容：" + " " + "│");
        
        // 处理多行内容
        String[] lines = wrapText(content, 74);
        for (String line : lines) {
            System.out.println(String.format("│   %-73s │", line));
        }
        
        System.out.println("└" + "─--------------------------------------" + "┘");
        System.out.println("\n");
    }
    
    /**
     * 文本居中
     */
    private String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        return " " + text + " ";
    }
    
    /**
     * 文本换行
     */
    private String[] wrapText(String text, int maxWidth) {
        if (text == null || text.length() <= maxWidth) {
            return new String[]{text != null ? text : ""};
        }
        
        // 简单的文本换行处理
        int lines = (int) Math.ceil((double) text.length() / maxWidth);
        String[] result = new String[lines];
        
        for (int i = 0; i < lines; i++) {
            int start = i * maxWidth;
            int end = Math.min(start + maxWidth, text.length());
            result[i] = text.substring(start, end);
        }
        
        return result;
    }
    
    /**
     * 内部短信记录类
     */
    private static class SmsRecord {
        private String messageId;
        private String phoneNumber;
        private String content;
        private String type;
        private LocalDateTime sendTime;
        private String status;
        private Long userId;
        private Integer priority;
        
        public SmsRecord(String messageId, String phoneNumber, String content, String type) {
            this.messageId = messageId;
            this.phoneNumber = phoneNumber;
            this.content = content;
            this.type = type;
            this.sendTime = LocalDateTime.now();
            this.status = "SENT";
        }
        
        // Getters and Setters
        public String getMessageId() { return messageId; }
        public String getPhoneNumber() { return phoneNumber; }
        public String getContent() { return content; }
        public String getType() { return type; }
        public LocalDateTime getSendTime() { return sendTime; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        public Long getUserId() { return userId; }
        public void setUserId(Long userId) { this.userId = userId; }
        public Integer getPriority() { return priority; }
        public void setPriority(Integer priority) { this.priority = priority; }
    }
}