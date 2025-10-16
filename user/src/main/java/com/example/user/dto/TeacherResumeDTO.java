package com.example.user.dto;

import com.example.user.entity.Department;
import com.example.user.entity.SRole;
import com.example.user.entity.TRole;

import java.util.Set;

public class TeacherResumeDTO {
    private Long id;
    private String teacherName;
    private String researchFields;
    private Set<SRole> orientedPeople;
    private String requirement;
    private Long departmentId;
    private String location;
    private TRole role;

    public Long getId(){return id;}
    public String getTeacherName(){return teacherName;}
    public String getResearchFields(){return researchFields;}
    public String getRequirement(){return requirement;}
    public String getLocation(){return location;}
    public TRole getRole(){return role;}
    public Long getDepartmentId(){return departmentId;}
    public Set<SRole> getOrientedPeople(){return orientedPeople;}
}
