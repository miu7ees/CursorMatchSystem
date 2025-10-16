//package com.example.user.chat.mq;
//
//import com.example.user.entity.Message;
//import com.example.user.repository.MessageRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.amqp.rabbit.annotation.RabbitListener;
//import org.springframework.messaging.simp.SimpMessagingTemplate;
//import org.springframework.stereotype.Component;
//
//import java.time.LocalDateTime;
//
//@Component
//@RequiredArgsConstructor
//public class ChatConsumer {
//    private final MessageRepository messageRepository;
//    private final SimpMessagingTemplate messagingTemplate;
//
//    @RabbitListener(queues="#{autoDeleteQueue.name}")
//    public void handleChatMessage(ChatMessageEvent event){
//        Message msg=new Message();
//        msg.setConversationId(event.getConversationId());
//        msg.setSenderId(event.getSenderId());
//        msg.setReceiverId(event.getReceiverId());
//        msg.setContent(event.getContent());
//        msg.setReadFlag(false);
//        msg.setCreatedAt(LocalDateTime.now());
//
//        messageRepository.save(msg);
//
//        System.out.println("1111111");
//        System.out.println(event.getReceiverId());
//        System.out.println("📨 convertAndSendToUser: " + event.getReceiverId());
//
//
//        messagingTemplate.convertAndSendToUser(
//                String.valueOf(event.getReceiverId()),
//                "/queue/messages",
//                msg
//        );
//    }
//}
