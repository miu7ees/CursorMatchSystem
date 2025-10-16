package com.example.user.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="conversations",indexes={
        @Index(name="idx_user1_user2",columnList="user1_id,user2_id"),
        @Index(name="idx_updated_at",columnList="updated_at")
})
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class Conversation {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(name="user1_id",nullable=false)
    private Long user1Id;

    @Column(name="user2_id",nullable=false)
    private Long user2Id;

    //逻辑为接收到消息初始都是未读的，打开窗口将对话的所有消息和这里的都改为已读
    @Column(name="is_unread",nullable=false,columnDefinition="TINYINT(1) DEFAULT 0")
    private boolean isUnread=false;//每次收到消息都会更新，这里始终记录接收到的最后一条消息的是否已读

    private String last_message="";//最后一条消息的消息信息

    @Column(name="update_at",nullable=false)
    private LocalDateTime updateAt= LocalDateTime.now();
}
