package com.example.user.chat.mq;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommentEvent implements Serializable {
    private Long teacherId;
    private Long userId;
    private String username;
    private String content;
    private LocalDateTime createTime;
}
