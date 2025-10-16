package com.example.user.service;


import com.example.user.chat.mq.CommentEvent;
import com.example.user.entity.Comment;
import com.example.user.repository.CommentRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.rabbit.listener.SimpleMessageListenerContainer;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class CommentQueueService {
    private final RabbitTemplate rabbitTemplate;
    private final AmqpAdmin amqpAdmin;
    private final DirectExchange chatExchange;
    private final ConnectionFactory connectionFactory;
    private final Jackson2JsonMessageConverter converter;
    private final SimpMessagingTemplate messagingTemplate;
    private final CommentRepository commentRepository;
    private final ObjectMapper objectMapper;

    public void publishComment(CommentEvent event){
        String routingKey="comment.teacher."+event.getTeacherId();
        ensureListener(event.getTeacherId());
        rabbitTemplate.convertAndSend(chatExchange.getName(),routingKey,event);
    }

    private final Map<Long,SimpleMessageListenerContainer> containers=new ConcurrentHashMap<>();

    private void ensureListener(Long teacher_id){
        if(containers.containsKey(teacher_id))return;
        registerTeacherListener(teacher_id);
    }

    public void registerTeacherListener(Long teacher_id){
        String queueName="comment.queue."+teacher_id;
        Queue queue=new Queue(queueName,true);
        amqpAdmin.declareQueue(queue);
        Binding binding= BindingBuilder.bind(queue).to(chatExchange).with("comment.teacher."+teacher_id);
        amqpAdmin.declareBinding(binding);

        SimpleMessageListenerContainer container=new SimpleMessageListenerContainer(connectionFactory);
        container.setQueueNames(queueName);
        container.setMessageListener((org.springframework.amqp.core.Message msg)->{
            try{
                Object payload=converter.fromMessage(msg);
                CommentEvent event=objectMapper.convertValue(payload,CommentEvent.class);

                Comment c=new Comment();
                c.setTeacherId(event.getTeacherId());
                c.setUserId(event.getUserId());
                c.setUsername(event.getUsername());
                c.setContent(event.getContent());
                c.setCreateTime(event.getCreateTime());
                commentRepository.save(c);

                messagingTemplate.convertAndSend(
                        "/topic/comments/"+event.getTeacherId(),
                        c
                );
            }catch(Exception e){
                e.printStackTrace();
            }
        });
        container.start();
    }


    public List<Comment> getCommentByTeacherId(Long teacher_id){
        return commentRepository.findByTeacherIdOrderByCreateTimeDesc(teacher_id);
    }
}
