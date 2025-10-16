package com.example.user.vo;

import com.example.user.entity.Department;
import com.example.user.entity.SRole;
import com.example.user.entity.TRole;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter  @Setter
public class TeacherRecommendVO {
    private Long id;
    private String name;
    private String researchFields;
    private Set<SRole> orientedPeople;
    private String requirement;
    private String departmentName;
    private String location;
    private TRole trole;
    private Long userId;

    public TeacherRecommendVO() {}

    public TeacherRecommendVO(Long id, String getname, String researchFields, Set<SRole> orientedPeople, String getrequirement, Department department, String getlocation, TRole trole, Long userId) {
        this.id = id;
        this.name = getname;
        this.researchFields = researchFields;
        this.orientedPeople = orientedPeople;
        this.requirement = getrequirement;
        this.departmentName = department.getName();
        this.location = getlocation;
        this.trole = trole;
        this.userId = userId;
    }
}
