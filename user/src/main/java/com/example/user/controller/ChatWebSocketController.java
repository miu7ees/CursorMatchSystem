package com.example.user.controller;

import com.example.user.chat.mq.ChatMessageEvent;
import com.example.user.chat.mq.ChatMqConfig;
import com.example.user.entity.Message;
import com.example.user.service.ChatQueueService;
import com.example.user.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.messaging.handler.annotation.*;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.time.LocalDateTime;

@Controller
@RequiredArgsConstructor
public class ChatWebSocketController {

    private final MessageService messageService;
    private final SimpMessagingTemplate messagingTemplate;
    private final RabbitTemplate rabbitTemplate;
    private final ChatQueueService chatQueueService;

    @MessageMapping("/chat.sendMessage")
    public void sendMessage(@Payload Message message) {
        //封装事件对象
        ChatMessageEvent event=new ChatMessageEvent(
                message.getConversationId(),
                message.getSenderId(),
                message.getReceiverId(),
                message.getContent(),
                LocalDateTime.now().toString()
        );

        Long receiverId=message.getReceiverId();

        chatQueueService.ensureQueueExists(receiverId);


        String routingKey=String.valueOf(message.getReceiverId());
        rabbitTemplate.convertAndSend(
                ChatMqConfig.CHAT_EXCHANGE,
                routingKey,
                event
        );
        System.out.printf("发送消息：sender=%d, receiver=%d, routingKey=%s%n",
                message.getSenderId(),
                message.getReceiverId(),
                routingKey);
    }
}
