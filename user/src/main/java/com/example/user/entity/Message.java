package com.example.user.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="messages",indexes={
        @Index(name="idx_conv_created",columnList="conversation_id,created_at"),
        @Index(name="idx_receiver_read",columnList="receiver_id,read_flag"),
        @Index(name="idx_sender_receiver",columnList="sender_id,receiver_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Message {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(unique=true)
    private String messageUuid;

    //关联会话
    @Column(name="conversation_id",nullable=false)
    private Long conversationId;

    // 发送者 / 接收者
    @Column(name = "sender_id", nullable = false)
    private Long senderId;

    @Column(name = "receiver_id", nullable = false)
    private Long receiverId;

    // 消息内容
    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    // 是否已读
    @Column(name = "read_flag", nullable = false)
    private boolean readFlag = false;

    // 时间戳
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

}
