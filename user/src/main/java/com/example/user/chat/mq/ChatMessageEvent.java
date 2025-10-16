package com.example.user.chat.mq;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChatMessageEvent implements Serializable {//可序列化成字节流在网络中传输
    private Long conversationId;
    private Long senderId;
    private Long receiverId;
    private String content;
    private String createdAt;
}
