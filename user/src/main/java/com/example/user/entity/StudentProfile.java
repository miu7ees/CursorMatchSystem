package com.example.user.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name="student_profile")
public class StudentProfile {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String introduction;
    private String directions;
    private String location;

    @Enumerated(EnumType.STRING)
    private SRole srole;

    @OneToOne
    @JoinColumn(name="user_id")
    @JsonBackReference
    private User user;


    public void setUser(User user) {this.user = user;}
    public User getUser() {return user;}
    public void setSrole(SRole srole) {this.srole = srole;}
    public SRole getSrole() {return srole;}
    public void setDirections(String directions) {this.directions = directions;}
    public String getDirections() {return directions;}
    public void setLocation(String location) {this.location = location;}
    public String getLocation() {return location;}
    public void setId(Long id) {this.id = id;}
    public Long getId() {return id;}
    public void setName(String name) {this.name = name;}
    public String getName() {return name;}
    public void setIntroduction(String introduction) {
        this.introduction = introduction;
    }
    public String getIntroduction() {return introduction;}

}
