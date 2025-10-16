package com.example.user.vo;

import java.util.Set;

public class TeacherVO {
    private String name;
    private String researchFields;
    private String requirement;
    private String departmentName;
    private String location;
    private Set<String> orientedPeople;

    public void setname(String name) {this.name = name;}
    public void setresearchFields(String researchFields) {this.researchFields = researchFields;}
    public void setrequirement(String requirement) {this.requirement = requirement;}
    public void setdepartmentName(String departmentName) {this.departmentName = departmentName;}
    public void setlocation(String location) {this.location = location;}
    public String getname() {return this.name;}
    public String getresearchFields() {return this.researchFields;}
    public String getrequirement() {return this.requirement;}
    public String getdepartmentName() {return this.departmentName;}
    public String getlocation() {return this.location;}
    public Set<String> getOrientedPeople() {return this.orientedPeople;}
    public void setOrientedPeople(Set<String> orientedPeople) {
        this.orientedPeople = orientedPeople;
    }

}
