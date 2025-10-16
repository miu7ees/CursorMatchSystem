package com.example.user.entity;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum SRole {
    UNDERGRADUATE("本科生"),
    MASTER("研究生"),
    PHD("博士"),
    POSTDOC("博士后");

    private final String label;

    SRole(String label){
        this.label=label;
    }

    @JsonValue
    public String getLabel(){return label;}
    @JsonCreator
    public static SRole fromLabel(String label){
        for(SRole role:values()){
            if(role.label.equals(label))return role;
        }
        throw new IllegalArgumentException("错误"+label);
    }
}
