package com.example.user.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
@Table(name="users")
public class User {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;


    private String account;
    private String password;
    @Column(unique=true)
    private String email;
    @Column(unique=true)
    private String telephone;

    @Enumerated(EnumType.STRING)
    private Role role;

    @OneToOne(mappedBy = "user",cascade=CascadeType.ALL)
    @JsonManagedReference
    private StudentProfile studentProfile;

    @OneToOne(mappedBy = "user",cascade=CascadeType.ALL)
    @JsonManagedReference
    private TeacherProfile teacherProfile;

    public void setId(Long id){this.id=id;}

    public String getPassword(){return password;}
    public Long getId(){return id;}
    public Role getRole(){return role;}
    public String getAccount(){return account;}
    public String getEmail(){return email;}
    public String getTelephone(){return telephone;}
    public void setAccount(String account){this.account=account;}
    public void setPassword(String password){this.password=password;}
    public void setRole(Role role){this.role=role;}
    public void setEmail(String email){this.email=email;}
    public void setTelephone(String telephone){this.telephone=telephone;}

}


