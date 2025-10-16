package com.example.user.chat.mq;

import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatMqConfig {
    public static final String CHAT_EXCHANGE="chat_exchange";

    @Bean
    public DirectExchange chatExchange(){
        return new DirectExchange(CHAT_EXCHANGE,true,false);
    }

//    //动态创建用户队列
//    public Queue createUserQueue(String userId){
//        return new Queue("chat.queue."+userId,true);
//    }
//
//
//    public Binding bindUserQueue(DirectExchange exchange,Queue queue,String userId){
//        return BindingBuilder.bind(queue).to(exchange).with(userId);
//    }



    @Bean
    public RabbitTemplate chatRabbitTemplate(ConnectionFactory connectionFactory,Jackson2JsonMessageConverter converter){
        RabbitTemplate rabbitTemplate=new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(converter);//自动注入了唯一的Jackson2JsonMessageConverterbean
        return rabbitTemplate;
    }

    @Bean
    public AmqpAdmin amqpAdmin(ConnectionFactory cf){
        return new RabbitAdmin(cf);
    }

    @Bean
    public SimpleRabbitListenerContainerFactory chatListenerContainerFactory(ConnectionFactory connectionFactory,Jackson2JsonMessageConverter converter){
        SimpleRabbitListenerContainerFactory factory=new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(converter);
        return factory;
    }
}
