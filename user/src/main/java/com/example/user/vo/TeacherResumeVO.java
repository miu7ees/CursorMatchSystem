package com.example.user.vo;

import com.example.user.entity.Role;
import com.example.user.entity.SRole;
import com.example.user.entity.TRole;

import java.util.Set;

public class TeacherResumeVO {
    private Long teacherId;
    private String teacherName;
    private String researchFields;
    private Set<SRole> orientedPeople;
    private String requirement;
    private String departmentName;
    private String location;
    private TRole role;

    public void setTeacherId(Long teacherId) {this.teacherId = teacherId;}
    public void setTeacherName(String teacherName) {this.teacherName = teacherName;}
    public void setResearchFields(String research_fields) {this.researchFields = research_fields;}
    public void setOrientedPeople(Set<SRole> oriented_people) {
        this.orientedPeople = oriented_people;
    }
    public void setRequirement(String requirement) {this.requirement = requirement;}
    public void setDepartmentName(String departmentName) {this.departmentName = departmentName;}
    public void setLocation(String location) {this.location = location;}
    public void setRole(TRole role) {this.role = role;}
    public Long getTeacherId() {return teacherId;}
    public String getTeacherName() {return teacherName;}
    public String getResearchFields() {return researchFields;}
    public String getRequirement() {return requirement;}
    public String getDepartmentName() {return departmentName;}
    public String getLocation() {return location;}
    public TRole getRole() {return role;}
    public Set<SRole> getOrientedPeople() {return orientedPeople;}

}
