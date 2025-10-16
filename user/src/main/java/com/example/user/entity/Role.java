package com.example.user.entity;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

//在枚举类里加一个 label 字段 + @JsonCreator / @JsonValue 配合 Jackson 自动序列化/反序列化。
public enum Role{
    STUDENT("学生"),
    TEACHER("导师");

    private final String label;
    Role(String label){
        this.label = label;
    }

    @JsonValue
    public String getLabel(){return label;}

    @JsonCreator
    public Role fromLabel(String label){
        for(Role role:values()){
            if(role.label.equals(label))return role;
        }
        throw new IllegalArgumentException("未知"+label);
    }
}

