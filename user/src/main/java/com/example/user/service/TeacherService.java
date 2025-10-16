package com.example.user.service;


import com.example.user.dto.TeacherDepartmentDTO;
import com.example.user.dto.TeacherRecommendDTO;
import com.example.user.dto.TeacherSearchDTO;
import com.example.user.entity.StudentProfile;
import com.example.user.entity.TeacherProfile;
import com.example.user.mq.producer.DataSyncProducer;
import com.example.user.repository.StudentProfileRepository;
import com.example.user.repository.TeacherProfileRepository;
import com.example.user.vo.TeacherRecommendVO;
import com.example.user.vo.TeacherVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import jakarta.persistence.criteria.Predicate;

@Service
public class TeacherService {

    @Autowired
    private TeacherProfileRepository teacherProfileRepository;

    private final DataSyncProducer dataSyncProducer;
    @Autowired
    private StudentProfileRepository studentProfileRepository;

    TeacherService(DataSyncProducer dataSyncProducer) {this.dataSyncProducer = dataSyncProducer;}
//封装分页查询的结果
//泛型 T：每条记录的数据类型，例如 TeacherVO
    public Page<TeacherVO> searchTeachers(TeacherSearchDTO dto) {
        Specification<TeacherProfile> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (dto.getDepartmentId() != null) {
                predicates.add(cb.equal(root.get("department").get("id"),dto.getDepartmentId()));
            }
            if(dto.getResearchFields()!=null){
                predicates.add(cb.like(root.get("ResearchFields"),"%"+dto.getResearchFields()+"%"));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
        Pageable pageable= PageRequest.of(dto.getPage()-1,dto.getPagesize());
        Page<TeacherProfile> page=teacherProfileRepository.findAll(spec,pageable);
        Page<TeacherVO> v= page.map(tp->{
            TeacherVO vo=new TeacherVO();
            vo.setname(tp.getname());
            vo.setresearchFields(tp.getResearchFields());
            vo.setlocation(tp.getlocation());
            vo.setOrientedPeople(tp.getOrientedPeople().stream().map(Enum::name).collect(Collectors.toSet()));
            vo.setrequirement(tp.getrequirement());
            vo.setdepartmentName(tp.getDepartment()!=null?tp.getDepartment().getName():null);
            return vo;
        });
        return v;
    }

    //recommend
    public Page<TeacherRecommendVO> Trecommend(TeacherRecommendDTO dto) {
        Pageable pageable=PageRequest.of(dto.getPage()-1,dto.getPageSize());
        Page<TeacherProfile> page=teacherProfileRepository.findAll(pageable);
        return page.map(tp->{
            TeacherRecommendVO vo=new TeacherRecommendVO();
            vo.setId(tp.getId());
            vo.setName(tp.getname());
            vo.setResearchFields(tp.getResearchFields());
            vo.setOrientedPeople(tp.getOrientedPeople());
            vo.setRequirement(tp.getrequirement());
            vo.setDepartmentName(tp.getDepartment()!=null?tp.getDepartment().getName():null);
            vo.setLocation(tp.getlocation());
            vo.setTrole(tp.getTrole());
            vo.setUserId(tp.getUser().getId());
            return vo;
        });

    }


    public Page<TeacherRecommendVO> findByDepartment(TeacherDepartmentDTO dto){
        Pageable pageable=PageRequest.of(dto.getPage()-1,dto.getPageSize());
        Page<TeacherProfile> page=teacherProfileRepository.findByDepartment_Name(dto.getName(),pageable);
        return page.map(tp->{
            TeacherRecommendVO vo=new TeacherRecommendVO();
            vo.setId(tp.getId());
            vo.setName(tp.getname());
            vo.setResearchFields(tp.getResearchFields());
            vo.setOrientedPeople(tp.getOrientedPeople());
            vo.setRequirement(tp.getrequirement());
            vo.setDepartmentName(tp.getDepartment()!=null?tp.getDepartment().getName():null);
            vo.setLocation(tp.getlocation());
            vo.setTrole(tp.getTrole());
            vo.setUserId(tp.getUser().getId());
            return vo;
        });
    }

    public TeacherRecommendVO findByTId(Long id){
        TeacherProfile tp=teacherProfileRepository.findById(id).orElse(null);
        TeacherRecommendVO vo=new TeacherRecommendVO();
        vo.setId(tp.getId());
        vo.setName(tp.getname());
        vo.setResearchFields(tp.getResearchFields());
        vo.setOrientedPeople(tp.getOrientedPeople());
        vo.setRequirement(tp.getrequirement());
        vo.setDepartmentName(tp.getDepartment()!=null?tp.getDepartment().getName():null);
        vo.setLocation(tp.getlocation());
        vo.setTrole(tp.getTrole());
        return vo;
    }

    public StudentProfile getBySUId(Long TeacherId){
        return studentProfileRepository.findByUserId(TeacherId).orElseThrow(()->new RuntimeException("<UNK>"));
    }
}
