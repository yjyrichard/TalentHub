
//	此资源由 58学课资源站 收集整理
//	想要获取完整课件资料 请访问：58xueke.com
//	百万资源 畅享学习
package com.imooc.controller;

import com.google.gson.Gson;
import com.imooc.api.mq.RabbitMQSMSConfig;
import com.imooc.base.BaseInfoProperties;
import com.imooc.grace.result.GraceJSONResult;
import com.imooc.grace.result.ResponseStatusEnum;
import com.imooc.pojo.Users;
import com.imooc.pojo.bo.RegistLoginBO;
import com.imooc.pojo.mq.SMSContentQO;
import com.imooc.pojo.vo.UsersVO;
import com.imooc.service.UsersService;
import com.imooc.utils.GsonUtils;
import com.imooc.utils.IPUtil;
import com.imooc.utils.JWTUtils;
//import com.imooc.utils.SMSUtils;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessagePostProcessor;
import org.springframework.amqp.core.ReturnedMessage;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

import static com.imooc.api.mq.RabbitMQSMSConfig.ROUTING_KEY_SMS_SEND_LOGIN;

/**
 * 通行证 作为给APP端使用
 */
@RestController
@RequestMapping("passport")
@Slf4j
public class PassportController extends BaseInfoProperties {

//    @Autowired
//    private SMSUtils smsUtils;

    @Autowired
    private JWTUtils jwtUtils;

    @Autowired
    private UsersService usersService;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @PostMapping("getSMSCode")
    public GraceJSONResult getSMSCode(String mobile,
                                      HttpServletRequest request) throws Exception {

        if (StringUtils.isBlank(mobile)) {//手机号为空，直接返回就行
            return GraceJSONResult.error();
        }

        // 获得用户ip 【设备IP】
        String userIp = IPUtil.getRequestIp(request);
        log.info("获取验证码请求 - 手机号: {}, IP: {}", mobile, userIp);

        // IP地址校验，防止异常IP
        if (StringUtils.isBlank(userIp)) {
            log.warn("无法获取用户IP地址，拒绝发送验证码");
            return GraceJSONResult.errorCustom(ResponseStatusEnum.SYSTEM_ERROR);
        }

        /*
        组合方案
        // 1. IP限制：同一IP，60秒只能发1次
        redis.setnx60s(MOBILE_SMSCODE + ":IP:" + userIp, "1");
        // 2. 手机号限制：同一手机号，60秒只能发1次
        redis.setnx60s(MOBILE_SMSCODE + ":MOBILE:" + mobile, "1");
        // 两个条件都满足才能发送
         */
        // 限制用户只能在60s以内获得一次验证码
        String ipLimitKey = MOBILE_SMSCODE + ":IP:" + userIp;
        redis.setnx60s(ipLimitKey, mobile);

        String code = (int)((Math.random() * 9 + 1) * 100000) + "";
//        smsUtils.sendSMS(mobile, code);

        // 使用消息队列异步解耦发送短信
        SMSContentQO smsContentQO = new SMSContentQO();
        smsContentQO.setMobile(mobile);
        smsContentQO.setContent(code);

        // 定义confirm回调
        rabbitTemplate.setConfirmCallback(new RabbitTemplate.ConfirmCallback() {
            /**
             * 回调函数
             * @param correlationData 相关性数据
             * @param ack 交换机是否成功接收到消息，true : 成功
             * @param cause 失败的原因
             */
            @Override
            public void confirm(CorrelationData correlationData, boolean ack, String cause) {
                log.info("进入confirm");
                log.info("correlationData: {}", correlationData.getId());
                if (ack) {
                    log.info("交换机成功接收到消息~{}",cause);
                }else{
                    log.info("交换机成接收到消息失败~ 失败原因：{}",cause);
                }

            }
        });

        // 定义return 回调  测试：改掉路由key 匹配不到队列
        rabbitTemplate.setReturnsCallback(new RabbitTemplate.ReturnsCallback() {
            @Override
            public void returnedMessage(ReturnedMessage returnedMessage) {
                log.info("进入return");
                log.info(returnedMessage.toString());
            }
        });

//        for (int i = 0; i < 10; i++) { //连续向队列发送10条
//            rabbitTemplate.convertAndSend(RabbitMQSMSConfig.SMS_EXCHANGE
//                    , ROUTING_KEY_SMS_SEND_LOGIN,
//                    GsonUtils.object2String(smsContentQO),
//                    new CorrelationData(UUID.randomUUID().toString()));
//        }

        // MessagePostProcessor messagePostProcessor
        // 消息处理的类对象 （对当前需要的超时ttl进行参数属性的设置）
//        MessagePostProcessor processor = new MessagePostProcessor() {
//            @Override
//            public Message postProcessMessage(Message message) throws AmqpException {
//                message.getMessageProperties().setExpiration(String.valueOf(10*1000));
//                return message;
//            }
//        };
        rabbitTemplate.convertAndSend(RabbitMQSMSConfig.SMS_EXCHANGE
                , ROUTING_KEY_SMS_SEND_LOGIN,
                GsonUtils.object2String(smsContentQO),
//                processor,
                message -> {
                    message.getMessageProperties().setExpiration(String.valueOf(10*1000));
                    return message;
                },
                new CorrelationData(UUID.randomUUID().toString()));

        log.info("验证码为：{}", code); //本地查看

        // 把验证码存入到redis，用于后续的注册登录进行校验
        redis.set(MOBILE_SMSCODE + ":" + mobile, code, 30 * 60);

        return GraceJSONResult.ok();
    }

    @PostMapping("login")
    public GraceJSONResult login(@Valid @RequestBody RegistLoginBO registLoginBO,
                                      HttpServletRequest request) throws Exception {

        String mobile = registLoginBO.getMobile();
        String code = registLoginBO.getSmsCode();

        // 1. 从redis中获得验证码进行校验判断是否匹配
        String redisCode = redis.get(MOBILE_SMSCODE + ":" + mobile);
        if (StringUtils.isBlank(redisCode) || !redisCode.equalsIgnoreCase(code)) {
            return GraceJSONResult.errorCustom(ResponseStatusEnum.SMS_CODE_ERROR);
        }

        // 2. 根据mobile查询数据库，判断用户是否存在
        Users user = usersService.queryMobileIsExist(mobile);
        if (user == null) {
            // 2.1 如果查询的用户为空，则表示没有注册过，则需要注册信息入库
            user = usersService.createUsers(mobile);
        }

        // 3. 保存用户token，分布式会话到redis中
//        String uToken = TOKEN_USER_PREFIX + SYMBOL_DOT + UUID.randomUUID().toString();
//        redis.set(REDIS_USER_TOKEN + ":" + user.getId(), uToken);
        String jwt = jwtUtils.createJWTWithPrefix(new Gson().toJson(user),
                                                    JWT_TOKEN_EXPIRE_TIME,
                                                    TOKEN_USER_PREFIX);

        // 4. 用户登录注册以后，删除redis中的短信验证码
        redis.del(MOBILE_SMSCODE + ":" + mobile);

        // 5. 返回用户的信息给前端
        UsersVO usersVO = new UsersVO();
        BeanUtils.copyProperties(user, usersVO);
        usersVO.setUserToken(jwt);

        return GraceJSONResult.ok(usersVO);
    }

    @PostMapping("logout")
    public GraceJSONResult logout(@RequestParam String userId,
                                      HttpServletRequest request) throws Exception {

        // 后端只需要清除用户的token信息即可，前端也需要清除相关的用户信息
        redis.del(REDIS_USER_TOKEN + ":" + userId);

        return GraceJSONResult.ok();
    }
}
