package com.imooc.mq;

import com.imooc.api.mq.RabbitMQSMSConfig;
import com.imooc.api.mq.RabbitMQSMSConfig_Death;
import com.rabbitmq.client.Channel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * 死信队列监听消费者
 */
@Slf4j
@Component
public class RabbitMQSMSConsumer_Death {


    /**
     *
     * @param message
     * @param channel
     * @throws IOException
     */
    // 手动确认
    @RabbitListener(queues = {RabbitMQSMSConfig_Death.SMS_QUEUE_DEATH})
    public void watchQueue(Message message, Channel channel) throws IOException {

        log.info("+++++++++++++++++++++++++++++++++++++++++++");
        String routingKey = message.getMessageProperties().getReceivedRoutingKey();
        log.info("routingKey = "+routingKey);


        String msg = new String(message.getBody());
        log.info("msg = "+msg);

        channel.basicAck(message.getMessageProperties().getDeliveryTag(),true);
        log.info("+++++++++++++++++++++++++++++++++++++++++++");
    }
}

