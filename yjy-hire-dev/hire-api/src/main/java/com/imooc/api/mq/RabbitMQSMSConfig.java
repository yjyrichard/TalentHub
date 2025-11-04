package com.imooc.api.mq;

import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * RabbitMQ 的配置类
 */
@Configuration
public class RabbitMQSMSConfig {

    // 定义交换机的名称
    public static final String SMS_EXCHANGE = "sms_exchange";
    public static final String SMS_QUEUE = "sms_queue";
    // 统一定义路由key
    public static final String ROUTING_KEY_SMS_SEND_LOGIN = "yangjiayu.sms.send.login";

    // 创建交换机
    @Bean(SMS_EXCHANGE)
    public Exchange exchange() {

        return ExchangeBuilder
                .topicExchange(SMS_EXCHANGE)
                .durable(true)
                .build();
    }

    // 创建队列
    @Bean(SMS_QUEUE)
    public Queue queue() {

        return QueueBuilder
                .durable(SMS_QUEUE)
                .withArgument("x-message-ttl", 30*1000)
                .withArgument("x-dead-letter-exchange", RabbitMQSMSConfig_Death.SMS_EXCHANGE_DEATH)
                .withArgument("x-dead-letter-routing-key",RabbitMQSMSConfig_Death.ROUTING_KEY_SMS_DEATH)
                .withArgument("x-max-length", 6) // 队列最大
                .build();
    }

    // 创建绑定关系
    @Bean
    public Binding smsBinding(@Qualifier(SMS_QUEUE) Queue queue,
                              @Qualifier(SMS_EXCHANGE) Exchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with("yangjiayu.sms.#").noargs();
    }
}









