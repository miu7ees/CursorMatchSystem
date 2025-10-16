package com.example.user.controller;

import com.example.user.dto.PageDTO;
import com.example.user.entity.StudentProfile;
import com.example.user.entity.TeacherProfile;
import com.example.user.search.entity.StudentProfileIndex;
import com.example.user.search.entity.TeacherProfileIndex;
import com.example.user.search.service.SearchService;
import com.example.user.vo.ApiResponse;
import com.example.user.vo.StudentRecommendVO;
import com.example.user.vo.TeacherRecommendVO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/search")
@RequiredArgsConstructor
public class SearchController {
    private final SearchService searchService;

    @GetMapping("/teacher")
    public ApiResponse<PageDTO<TeacherRecommendVO>> searchTeachers(@RequestParam(required=false)String researchFields, @RequestParam(required=false)String requirement,@RequestParam Integer ipage,@RequestParam Integer pagesize){
        try{
            List<TeacherProfile> teachers=searchService.searchTeachers(researchFields,requirement,ipage,pagesize);

            List<TeacherRecommendVO> volist=teachers.stream().map(t->new TeacherRecommendVO(t.getId(),t.getname(),t.getResearchFields(),t.getOrientedPeople(),t.getrequirement(),t.getDepartment(),t.getlocation(),t.getTrole(),t.getUser().getId())).toList();
            PageDTO<TeacherRecommendVO> result=new PageDTO<>(volist, (long) volist.size(),ipage,pagesize);
            return ApiResponse.success(result);
        }catch(Exception e){
            return ApiResponse.fail(e.getMessage());
        }
    }

    @GetMapping("/student")
    public ApiResponse<PageDTO<StudentRecommendVO>> searchStudents(@RequestParam(required=false)String introduction,@RequestParam(required = false)String directions,@RequestParam Integer ipage,@RequestParam Integer pagesize){
        try{
            List<StudentProfile> students=searchService.searchStudents(introduction,directions,ipage,pagesize);
           List<StudentRecommendVO> volist=students.stream().map(s->new StudentRecommendVO(s.getId(),s.getName(),s.getIntroduction(),s.getDirections(),s.getLocation(),s.getSrole(),s.getUser().getId())).toList();
           PageDTO<StudentRecommendVO> result=new PageDTO<>(volist,(long) volist.size(),ipage,pagesize);
            return ApiResponse.success(result);
        }catch(Exception e){
            return ApiResponse.fail(e.getMessage());
        }
    }

}
