package com.example.user.entity;

import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name="department")
public class Department {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false,unique=true)
    private String name;

    //反向关联教师
    @OneToMany(mappedBy="department")
    private Set<TeacherProfile> teachers;

    public void setId(Long id){
        this.id=id;
    }
    public Long getId(){
        return id;
    }
    public void setName(String name){this.name=name;}
    public String getName(){return name;}
    public void setTeachers(Set<TeacherProfile> teachers){this.teachers=teachers;}
    public Set<TeacherProfile> getTeachers(){return teachers;}
}
