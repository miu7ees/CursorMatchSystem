package com.example.user.mq.config;

import com.example.user.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data @AllArgsConstructor
@NoArgsConstructor
public class DataSyncMessage implements Serializable {
    private Role type;
    private Long id;
}
