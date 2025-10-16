package com.example.user.dto;


import com.example.user.entity.SRole;

public class StudentResumeDTO {
    private Long id;
    private String name;
    private String introduction;
    private String directions;
    private String location;

    private SRole srole;

    public Long getId(){return id;}
    public String getName(){return name;}
    public String getIntroduction(){return introduction;}
    public String getDirections(){return directions;}
    public String getLocation(){return location;}
    public SRole getSrole(){return srole;}

}
