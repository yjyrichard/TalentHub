package com.imooc.api.mq;

import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * RabbitMQ 的配置类(用于死信队列的配置)
 */
@Configuration
public class RabbitMQSMSConfig_Death {

    // 定义交换机的名称
    public static final String SMS_EXCHANGE_DEATH = "sms_exchange_death";
    public static final String SMS_QUEUE_DEATH = "sms_queue_death";
    // 统一定义路由key
    public static final String ROUTING_KEY_SMS_DEATH = "death.sms.display";

    // 创建交换机
    @Bean(SMS_EXCHANGE_DEATH)
    public Exchange exchange() {

        return ExchangeBuilder
                .topicExchange(SMS_EXCHANGE_DEATH)
                .durable(true)
                .build();
    }

    // 创建队列
    @Bean(SMS_QUEUE_DEATH)
    public Queue queue() {

        return QueueBuilder
                .durable(SMS_QUEUE_DEATH)
//                .withArgument("x-message-ttl", 10*1000)
                .build();
    }

    // 创建绑定关系
    @Bean
    public Binding smsDeathBinding(@Qualifier(SMS_QUEUE_DEATH) Queue queue,
                              @Qualifier(SMS_EXCHANGE_DEATH) Exchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with("dead.sms.*").noargs();
    }
}









