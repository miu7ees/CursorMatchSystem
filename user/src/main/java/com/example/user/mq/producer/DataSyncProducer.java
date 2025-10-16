package com.example.user.mq.producer;

import com.example.user.mq.config.DataSyncMessage;
import com.example.user.mq.config.MqConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class DataSyncProducer {
    private final RabbitTemplate rabbitTemplate;

    public DataSyncProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendMessage(DataSyncMessage message){
        rabbitTemplate.convertAndSend(MqConfig.EXCHANGE,MqConfig.ROUTING_KEY,message);
    }
}
