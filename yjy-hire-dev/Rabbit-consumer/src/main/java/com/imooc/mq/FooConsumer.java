package com.imooc.mq;

import com.rabbitmq.client.*;

import java.io.IOException;

/**
 * 构建简单模式的消费者，消费消息
 */
public class FooConsumer {

    public static void main(String[] args) throws Exception {

        //1.创建连接工厂以及相关的参数配置
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("111.170.33.18");
        factory.setPort(46051);
        factory.setVirtualHost("/");
        factory.setUsername("admin");
        factory.setPassword("admin");

        //2.通过工程创建连接Connection
        Connection connection = factory.newConnection();

        //3.创建管道Channel
        Channel channel = connection.createChannel();

        //4创建队列 Queue (简单模式不需要交换机Exchange)
        /**
         * queue: 队列名
         * durable: 是否持久化 true：重启之后，队列依然存在，false则不存在
         * exclusive: 是否独占 true：只能有一个消费者监听这个队列，一般设置为false
         * autoDelete: 是否自动删除，true:当没有消费者的时候，则自动删除这个队列
         * arguments: map类型的其他参数
         */
        channel.queueDeclare("queue1",true,false,false,null);

        /**
         * queue: 监听的队列名
         * autoAck: 是否自动确认：true:告知mq消息已经被消费了
         * callback: 回调函数，处理监听的消息
         */
        Consumer consumer = new DefaultConsumer(channel){
            //ctrl + o

            /**
             * 重写消息配送方法
             * @param consumerTag 消息的标签
             * @param envelope 信封（一些信息，比如交换机路由等等i休尼希）
             * @param properties 配置信息
             * @param body 收到的消息数据
             * @throws IOException
             */
            @Override
            public void handleDelivery(String consumerTag, Envelope envelope, AMQP.BasicProperties properties, byte[] body) throws IOException {
                System.out.println("consumerTag="+consumerTag);
                System.out.println("envelope="+envelope);
                System.out.println("properties="+properties);
                System.out.println("body="+new String(body));
            }
        };

       channel.basicConsume("hello",true,consumer);


    }
}
