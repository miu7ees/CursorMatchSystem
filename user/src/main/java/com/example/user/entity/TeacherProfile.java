package com.example.user.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name="teacher_profile")
public class TeacherProfile {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String researchFields;

    @ElementCollection(targetClass=SRole.class)
    @Enumerated(EnumType.STRING)
    @CollectionTable(name="teacher_oriented_people",joinColumns=@JoinColumn(name="teacher_id"))
    @Column(name="srole")
    private Set<SRole> orientedPeople;
    private String requirement;//自由度比较高

    @ManyToOne
    @JoinColumn(name="department_id")
    private Department department;
    private String location;

    @Enumerated(EnumType.STRING)
    private TRole trole;

    //@JoinColumn(name="user_id") → 会在当前表（student_profile）新增一列 user_id，并且建立外键约束指向 users.id。
//mappedBy="user" → 不会新增 user_id 列，它只是告诉 JPA：外键已经在对方表里定义好了，我这边只是“被动映射”
    @OneToOne
    @JoinColumn(name="user_id")
    @JsonBackReference
    private User user;

    public String getname(){return name;}
    public void setname(String name){this.name = name;}
    public String getResearchFields(){return researchFields;}
    public void setResearchFields(String research_fields){this.researchFields = research_fields;}
    public Set<SRole> getOrientedPeople(){return orientedPeople;}
    public void setOrientedPeople(Set<SRole> oriented_people){
        this.orientedPeople = oriented_people;
    }
    public String getrequirement(){return requirement;}
    public void setrequirement(String requirement){this.requirement = requirement;}
    public Department getDepartment(){return department;}
    public void setDepartment(Department department){this.department = department;}
    public String getlocation(){return location;}
    public void setlocation(String location){this.location = location;}
    public TRole getTrole(){return trole;}
    public void setTrole(TRole trole){this.trole = trole;}
    public User getUser(){return user;}
    public void setUser(User user){this.user = user;}
    public Long getId(){return id;}
    public void setId(Long id){this.id = id;}

}
