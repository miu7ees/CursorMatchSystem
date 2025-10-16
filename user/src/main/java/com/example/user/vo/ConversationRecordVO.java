package com.example.user.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ConversationRecordVO {
    Long user1Id;
    Long user2Id;
    Long conversationId;
    String name;
    LocalDateTime conversationTime;
    String description;
    String lastMessage;
    Boolean isUnRead;
}
