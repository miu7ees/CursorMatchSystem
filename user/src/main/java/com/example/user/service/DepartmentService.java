package com.example.user.service;

import com.example.user.entity.Department;
import com.example.user.repository.DepartmentRepository;
import com.example.user.vo.DepartmentVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepository departmentRepository;

    public String getDepartmentName(Long id){
        return departmentRepository.findById(id).map(Department::getName).orElse("其他");
    }

    public List<DepartmentVO> getAllDepartment(){
        return departmentRepository.findAll().stream().map(d->new DepartmentVO(d.getId(),d.getName())).collect(Collectors.toList());
    }
}
