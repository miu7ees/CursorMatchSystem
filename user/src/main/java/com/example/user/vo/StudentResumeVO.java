package com.example.user.vo;

import com.example.user.entity.SRole;

public class StudentResumeVO {
    private Long id;
    private String name;
    private String introduction;
    private String directions;
    private String location;

    private SRole srole;

    public void setId(Long id) {this.id=id;}
    public void setName(String name){this.name=name;}
    public void setIntroduction(String introduction){this.introduction=introduction;}
    public void setDirections(String directions){this.directions=directions;}
    public void setLocation(String location){this.location=location;}
    public void setSrole(SRole srole){this.srole=srole;}
    public Long getId(){return id;}
    public String getName(){return name;}
    public String getIntroduction(){return introduction;}
    public String getDirections(){return directions;}
    public String getLocation(){return location;}
    public SRole getSrole(){return srole;}

}
