package com.example.user.controller;

import com.example.user.dto.PageDTO;
import com.example.user.dto.StudentRecommendDTO;
import com.example.user.dto.StudentResumeDTO;

import com.example.user.dto.TeacherDepartmentDTO;
import com.example.user.entity.Comment;
import com.example.user.entity.StudentProfile;
import com.example.user.entity.TeacherProfile;
import com.example.user.service.*;
import com.example.user.vo.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentResumeService studentResumeService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private TeacherService teacherService;

    @Autowired
    private CommentQueueService commentQueueService;

    @PostMapping(value = "/resume/update",consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ApiResponse<StudentResumeVO> update(@RequestBody StudentResumeDTO dto){
        try{
            StudentResumeVO result=studentResumeService.update(dto);
            return ApiResponse.success(result);
        }catch(Exception e){
            return ApiResponse.fail(e.getMessage());
        }

    }


    @GetMapping("/resume/show")
    public ApiResponse<StudentResumeVO> showS(@RequestParam("id")Long userid){
        try{
            System.out.println(userid);
            StudentResumeVO result=studentResumeService.show(userid);
            return ApiResponse.success(result);
        }catch(Exception e){
            return ApiResponse.fail(e.getMessage());
        }
    }

    @PostMapping("/recommend")
    public ApiResponse<PageDTO<StudentRecommendVO>> recommend(@RequestBody StudentRecommendDTO dto){
        try{
            Page<StudentRecommendVO> page=studentService.Srecommend(dto);
            PageDTO<StudentRecommendVO> result=new PageDTO<>(page.getContent(),page.getTotalElements(),dto.getPage(),dto.getPageSize());
            return ApiResponse.success(result);
        }catch(Exception e){
            return ApiResponse.fail(e.getMessage());
        }
    }

    @PostMapping("/department")
    public ApiResponse<PageDTO<TeacherRecommendVO>> Tdepartment(@RequestBody TeacherDepartmentDTO dto){
        try{
            System.out.println(dto);
            Page<TeacherRecommendVO> page=teacherService.findByDepartment(dto);
            PageDTO<TeacherRecommendVO> result=new PageDTO<>(page.getContent(),page.getTotalElements(),dto.getPage(),dto.getPageSize());
            return ApiResponse.success(result);
        }catch(Exception e){
            return ApiResponse.fail(e.getMessage());
        }
    }

    @GetMapping("/department/show")
    public ApiResponse<List<DepartmentVO>> getDepartmentAll(){
        try{
            List<DepartmentVO> result=departmentService.getAllDepartment();
            return ApiResponse.success(result);

        }catch(Exception e){
            return ApiResponse.fail(e.getMessage());
        }
    }

    @GetMapping("/findTeacherById/{id}")
    public TeacherRecommendVO findByTId(@PathVariable Long id){
        return teacherService.findByTId(id);
    }

    @GetMapping("/comments/{teacher_id}")
    public ApiResponse<List<Comment>> getComments(@PathVariable Long teacher_id){
        return ApiResponse.success(commentQueueService.getCommentByTeacherId(teacher_id));
    }
    @GetMapping("/comments/TeacherProfile")
    public ApiResponse<TeacherProfile> GetTPro(@RequestParam("UserId") Long UserId){
        try{
            System.out.println(UserId);
            return ApiResponse.success(studentService.getByTUId(UserId));
        }catch(Exception e){
            return ApiResponse.fail(e.getMessage());
        }
    }
}
