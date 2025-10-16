package com.example.user.service;


import com.example.user.chat.mq.ChatMessageEvent;
import com.example.user.entity.Message;
import com.example.user.repository.MessageRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.listener.SimpleMessageListenerContainer;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class ChatQueueService {
    private final AmqpAdmin amqpAdmin;
    private final DirectExchange chatExchange;
    private final ConnectionFactory connectionFactory;
    private final Jackson2JsonMessageConverter converter;
    private final SimpMessagingTemplate messagingTemplate;
    private final MessageRepository messageRepository;
    private final ObjectMapper objectMapper;

    private final Map<String, SimpleMessageListenerContainer> containers = new ConcurrentHashMap<>();


    //确保队列存在（懒加载）
    public void ensureQueueExists(Long userId) {
        String userKey = String.valueOf(userId);
        String queueName = "chat.queue." + userKey;

        Queue queue = new Queue(queueName, true);//持久化队列
        amqpAdmin.declareQueue(queue);//幂等
        Binding binding = BindingBuilder.bind(queue).to(chatExchange).with(userKey);
        amqpAdmin.declareBinding(binding);//幂等
    }

    //用户上线时注册listener并推送离线消息
    public void registerUser(Long userId) {
        ensureQueueExists(userId);
        String userKey = String.valueOf(userId);
        String queueName = "chat.queue." + userKey;

        if (containers.containsKey(userKey)) {
            System.out.println("User " + userId + "already has listener");
            return;
        }

        //创建listener
        SimpleMessageListenerContainer container = new SimpleMessageListenerContainer(connectionFactory);
        container.setQueueNames(queueName);

        container.setMessageListener((org.springframework.amqp.core.Message amqpMessage) -> {
            try {
                Object payload = converter.fromMessage(amqpMessage);
                ChatMessageEvent event = objectMapper.convertValue(payload, ChatMessageEvent.class);

                //保存数据库
                Message msg = new Message();
                msg.setConversationId(event.getConversationId());
                msg.setSenderId(event.getSenderId());
                msg.setReceiverId(event.getReceiverId());
                msg.setContent(event.getContent());
                msg.setReadFlag(false);
                msg.setCreatedAt(LocalDateTime.now());
//                messageRepository.save(msg);//存到消息仓库

                //推送给用户
                messagingTemplate.convertAndSendToUser(
                        String.valueOf(event.getReceiverId()),
                        "/queue/messages",
                        msg
                );
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        container.start();
        containers.put(userKey, container);
        System.out.println("Listen started for user" + userId);

        //用户上线时立即推送离线消息（数据库+队列未消费）
        pushOfflineMessages(userId);
    }

    //用户下线时只停listener，不铲除队列
    public void unregisterUser(Long userId) {
        String userKey = String.valueOf(userId);
        SimpleMessageListenerContainer container = containers.remove(userKey);
        if (container != null) {
            container.stop();
            System.out.println("Stopped listening for user" + userId);
        }

    }

    //上线时推送离线消息（数据库未读的消息）
    private void pushOfflineMessages(Long userId) {
        List<Message> offlineMessages = messageRepository.findByReceiverIdAndReadFlagFalse(userId);
        offlineMessages.forEach(msg -> {
            messagingTemplate.convertAndSendToUser(
                    String.valueOf(userId),
                    "/queue/messages",
                    msg
            );
        });
        System.out.println("Pushed" + offlineMessages.size() + "offline messages to user" + userId);
    }
}

//    public void ensureQueueExists(Long userId){
//        String userKey=String.valueOf(userId);
//
//    }
//
//    public void registerUser(Long userId){
//        System.out.println("Registered queue & listener for user "+userId);
//        String userKey=String.valueOf(userId);
//        String queueName="chat.queue."+userKey;
//
//        if(containers.containsKey(userKey)){
//            System.out.println("User "+userId+" is already registered for queue "+queueName);
//            return;//已经注册并启动监听
//        }
//
//        //1.申明队列2.持久绑定
//        Queue queue=new Queue(queueName,true);
//        amqpAdmin.declareQueue(queue);
//        Binding binding= BindingBuilder.bind(queue).to(chatExchange).with(userKey);
//        amqpAdmin.declareBinding(binding);
//
//        SimpleMessageListenerContainer container=new SimpleMessageListenerContainer(connectionFactory);
//        container.setQueueNames(queueName);
//
//        container.setMessageListener((org.springframework.amqp.core.Message amqpMessage)->{
//            try{
//                Object payload = converter.fromMessage(amqpMessage);
//                ChatMessageEvent event;
//                if(payload instanceof ChatMessageEvent){
//                    event=(ChatMessageEvent) payload;
//                }else{
//                    event=objectMapper.convertValue(payload,ChatMessageEvent.class);
//                }
//
//                Message msg=new Message();
//                msg.setConversationId(event.getConversationId());
//                msg.setSenderId(event.getSenderId());
//                msg.setReceiverId(event.getReceiverId());
//                msg.setContent(event.getContent());
//                msg.setReadFlag(false);
//                msg.setCreatedAt(LocalDateTime.now());
//                messageRepository.save(msg);
//
//                messagingTemplate.convertAndSendToUser(
//                        String.valueOf(event.getReceiverId()),
//                        "/queue/messages",
//                        msg
//                );
//            }catch(Exception e){System.out.println(e.getMessage());}
//        });
//
//        try {
//            container.start();
//            containers.put(userKey, container);
//            System.out.println("Registered queue & listener for user " + userKey);
//        } catch (Exception e) {
//            e.printStackTrace();
//            System.out.println("Failed to start listener for user " + userKey);
//        }
//
//    }
//
//    public void unregisterUser(Long userId){
//        String userKey=String.valueOf(userId);
//        String queueName="chat.queue."+userKey;
//
//        SimpleMessageListenerContainer container=containers.remove(userKey);
//        if(container!=null){
//            container.stop();
//        }
//
//        try{
//            amqpAdmin.deleteQueue(queueName);
//        }catch(Exception e){
//            e.printStackTrace();
//        }
//        System.out.println("Unregistered queue & listener for user " + userKey);
//    }
//}


