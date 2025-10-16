package com.example.user.vo;

import lombok.Data;

@Data
public class DepartmentVO {
    private Long id;
    private String name;

    public DepartmentVO(Long id,String name){
        this.id=id;
        this.name=name;
    }
}
