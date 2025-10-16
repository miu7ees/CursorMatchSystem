package com.example.user.controller;

import com.example.user.dto.*;
import com.example.user.entity.StudentProfile;
import com.example.user.entity.TeacherProfile;
import com.example.user.service.DepartmentService;
import com.example.user.service.StudentService;
import com.example.user.service.TeacherResumeService;
import com.example.user.service.TeacherService;
import com.example.user.vo.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/teacher")
public class TeacherController {
    @Autowired
    private TeacherService teacherService;

    @Autowired
    private TeacherResumeService teacherResumeService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private StudentService studentService;


    @GetMapping("/search")
    public ResponseEntity<PageDTO<TeacherVO>> search(TeacherSearchDTO dto){
        Page<TeacherVO> page=teacherService.searchTeachers(dto);
        PageDTO<TeacherVO> response=new PageDTO<>(page.getContent(),page.getTotalElements(),dto.getPage(),dto.getPagesize());
        return ResponseEntity.ok(response);
    }





    @PostMapping(value="/resume/update",consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<TeacherResumeVO> update(@RequestBody TeacherResumeDTO dto){
        TeacherProfile service=teacherResumeService.update(dto);
        TeacherResumeVO tv=new TeacherResumeVO();
        tv.setTeacherId(service.getId());
        tv.setTeacherName(service.getname());
        tv.setOrientedPeople(service.getOrientedPeople());
        tv.setDepartmentName(departmentService.getDepartmentName(dto.getDepartmentId()));
        tv.setRequirement(service.getrequirement());
        tv.setLocation(String.valueOf(service.getlocation()));
        tv.setRole(service.getTrole());
        tv.setResearchFields(service.getResearchFields());
        return ResponseEntity.ok(tv);
    }

    @GetMapping("/resume/show")
    public ApiResponse<TeacherResumeVO> showT(@RequestParam("id")Long userid){
        try{
            TeacherResumeVO result=teacherResumeService.show(userid);
            return ApiResponse.success(result);
        }catch(Exception e){
            return ApiResponse.fail(e.getMessage());
        }
    }

    @PostMapping("/recommend")
    public ApiResponse<PageDTO<TeacherRecommendVO>> Trecommend(@RequestBody TeacherRecommendDTO dto){
        try{
            Page<TeacherRecommendVO> page=teacherService.Trecommend(dto);
            PageDTO<TeacherRecommendVO> response=new PageDTO<>(page.getContent(),page.getTotalElements(),dto.getPage(),dto.getPageSize());
            return ApiResponse.success(response);
        }catch(Exception e){
            return ApiResponse.fail(e.getMessage());
        }
    }

    @GetMapping("/findStudentById/{id}")
    public StudentRecommendVO findStudentById(@PathVariable("id") Long id){
        System.out.println(id);
        return studentService.findBySId(id);
    }

    @GetMapping("/comments/StudentProfile")
    public ApiResponse<StudentProfile> getStuPro(@RequestParam("UserId") Long UserId){
        try{
            return ApiResponse.success(teacherService.getBySUId(UserId));
        }catch(Exception e){
            return ApiResponse.fail(e.getMessage());
        }
    }
}
