package com.example.user.service;

import com.example.user.dto.StudentRecommendDTO;
import com.example.user.entity.StudentProfile;
import com.example.user.entity.TeacherProfile;
import com.example.user.repository.StudentProfileRepository;
import com.example.user.repository.TeacherProfileRepository;
import com.example.user.vo.StudentRecommendVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@Service
public class StudentService {
    @Autowired
    private StudentProfileRepository studentProfileRepository;
    @Autowired
    private TeacherProfileRepository teacherProfileRepository;

    public Page<StudentRecommendVO> Srecommend(StudentRecommendDTO dto){
        Pageable pageable=PageRequest.of(dto.getPage()-1,dto.getPageSize());
        Page<StudentProfile> psp=studentProfileRepository.findAll(pageable);
        return psp.map(sp->{
            StudentRecommendVO vo=new StudentRecommendVO();
            vo.setId(sp.getId());
            vo.setName(sp.getName());
            vo.setIntroduction(sp.getIntroduction());
            vo.setDirections(sp.getDirections());
            vo.setLocation(sp.getLocation());
            vo.setSrole(sp.getSrole());
            vo.setUserId(sp.getUser().getId());
            return vo;
        });
    }

    public StudentRecommendVO findBySId(Long id){
        StudentProfile sp=studentProfileRepository.findById(id).orElse(null);
        StudentRecommendVO vo=new StudentRecommendVO();
        vo.setId(sp.getId());
        vo.setName(sp.getName());
        vo.setIntroduction(sp.getIntroduction());
        vo.setDirections(sp.getDirections());
        vo.setLocation(sp.getLocation());
        vo.setSrole(sp.getSrole());
        System.out.println(vo);
        return vo;
    }

    public TeacherProfile getByTUId(Long UserId){
        return teacherProfileRepository.findByUserId(UserId).orElseThrow(()->new RuntimeException("<UNK>"));
    }
}
