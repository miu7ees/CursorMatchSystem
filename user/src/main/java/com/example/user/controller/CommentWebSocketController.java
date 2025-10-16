package com.example.user.controller;

import com.example.user.chat.mq.CommentEvent;
import com.example.user.entity.Comment;
import com.example.user.service.CommentQueueService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Controller;

import java.time.LocalDateTime;

@Controller
@RequiredArgsConstructor
public class CommentWebSocketController {
    private final CommentQueueService commentQueueService;

    @MessageMapping("/comment.send")
    public void sendComment(@Payload Comment comment){
        CommentEvent event=new CommentEvent(
                comment.getTeacherId(),
                comment.getUserId(),
                comment.getUsername(),
                comment.getContent(),
                LocalDateTime.now()
        );

        commentQueueService.publishComment(event);
    }

}
