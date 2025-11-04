package com.imooc.mq;

import com.imooc.api.mq.RabbitMQSMSConfig;
import com.imooc.pojo.mq.SMSContentQO;
import com.imooc.utils.GsonUtils;
import com.imooc.utils.SMSUtilsRetry;
import com.rabbitmq.client.AMQP;
import com.rabbitmq.client.Channel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.io.IOException;

/**
 * 短信监听消费者
 */
@Slf4j
@Component
public class RabbitMQSMSConsumer {

//    @Resource
//    private SMSUtils smsUtils;

    /**
     * 监听队列并且处理消息
     * @param payload
     * @param message
     */
//    @RabbitListener(queues = {RabbitMQSMSConfig.SMS_QUEUE})
//    public void watchQueue(String payload, Message message){
//
//        log.info("payload = "+ payload);
//
//        String routingKey = message.getMessageProperties().getReceivedRoutingKey();
//        log.info("routingKey = "+routingKey);
//
//        String msg = payload;
//        log.info("msg = "+msg);
//
//        if(routingKey.equalsIgnoreCase(RabbitMQSMSConfig.ROUTING_KEY_SMS_SEND_LOGIN)){
//            // 此处为短信发送的消息消费处理
//            SMSContentQO smsContentQO = GsonUtils.stringToBean(msg, SMSContentQO.class);
////            smsUtil.send(smsContentQO.getMobile(),smsContentQO.getContent())
//            log.info("消费成功了！！！！！！！！ = "+smsContentQO);
//
//        }
//    }


    /**
     *
     * @param message
     * @param channel
     * @throws IOException
     */
    // 手动确认
    @RabbitListener(queues = {RabbitMQSMSConfig.SMS_QUEUE})
    public void watchQueue(Message message, Channel channel) throws IOException {

        String routingKey = message.getMessageProperties().getReceivedRoutingKey();
        log.info("routingKey = "+routingKey);

//        int a = 1/0; 不断报错！

        String msg = new String(message.getBody());
        log.info("msg = "+msg);

        /**
         * deliveryTag ： 消息投递的标签
         * multiple ：批量确认所有消费者获得的消息
         */
        try {
            channel.basicAck(message.getMessageProperties().getDeliveryTag(),true);
        } catch (IOException e) {
            e.printStackTrace();
            /**
             * requeue: true 重回队列 false: 丢弃消息
             */
            channel.basicNack(message.getMessageProperties().getDeliveryTag(),
                    true,
                    true);//重回队列
        }


    }
}

