package com.example.user.vo;

import com.example.user.entity.SRole;
import lombok.Data;

@Data
public class StudentRecommendVO {
    private Long id;
    private String name;
    private String introduction;
    private String directions;
    private String location;
    private SRole srole;
    private Long userId;


    public StudentRecommendVO(){}

    public StudentRecommendVO(Long id, String name, String introduction, String directions, String location, SRole srole,Long userId) {
            this.id = id;
            this.name = name;
            this.introduction = introduction;
            this.directions = directions;
            this.location = location;
            this.srole = srole;
            this.userId = userId;

    }
}
