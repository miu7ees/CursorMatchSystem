package com.example.user.dto;

import lombok.Data;

@Data
public class MessageDTO {
    Long conversationId;
    Long senderId;
    Long receiverId;
    String content;
}
