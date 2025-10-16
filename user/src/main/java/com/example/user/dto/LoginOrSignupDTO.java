package com.example.user.dto;

import com.example.user.entity.Role;

public class LoginOrSignupDTO {
    private String account;
    private String password;
    private String email;
    private String telephone;
    private Role role;

    public String getAccount(){return account;}
    public String getPassword(){return password;}
    public String getEmail(){return email;}
    public String getTelephone(){return telephone;}
    public Role getRole(){return role;}

}
