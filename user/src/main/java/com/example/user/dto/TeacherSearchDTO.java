package com.example.user.dto;

import com.example.user.entity.TeacherProfile;

public class TeacherSearchDTO {
    private String teacherName;
    private Long departmentId;
    private String researchFields;
    private Integer page;
    private Integer pagesize=10;

    public Long getDepartmentId(){return departmentId;}
    public void setDepartmentId(Long departmentId){this.departmentId=departmentId;}
    public String getTeacherName(){return teacherName;}
    public void setTeacherName(String teacherName){this.teacherName=teacherName;}
    public String getResearchFields(){return researchFields;}
    public void setResearchFields(String researchFields){this.researchFields=researchFields;}
    public Integer getPage(){return page;}
    public void setPage(Integer page){this.page=page;}
    public Integer getPagesize(){return pagesize;}
    public void setPagesize(Integer pagesize){this.pagesize=pagesize;}

}
