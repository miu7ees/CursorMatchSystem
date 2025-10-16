package com.example.user.service;

import com.example.user.dto.StudentResumeDTO;
import com.example.user.entity.Role;
import com.example.user.entity.StudentProfile;
import com.example.user.entity.User;
import com.example.user.mq.config.DataSyncMessage;
import com.example.user.mq.producer.DataSyncProducer;
import com.example.user.repository.StudentResumeRepository;
import com.example.user.repository.UserRepository;
import com.example.user.vo.StudentResumeVO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentResumeService {

    @Autowired
    private StudentResumeRepository studentResumeRepository;
    @Autowired
    private final DataSyncProducer dataSyncProducer;
    @Autowired
    private UserRepository userRepository;

    public StudentResumeService(DataSyncProducer dataSyncProducer){
        this.dataSyncProducer=dataSyncProducer;
    }

    @Transactional
    public void saveStudent(StudentProfile sp){
        studentResumeRepository.save(sp);
        dataSyncProducer.sendMessage(new DataSyncMessage(Role.STUDENT,sp.getId()));
    }

    public StudentResumeVO update(StudentResumeDTO dto){
        StudentProfile sp=studentResumeRepository.findByUserId(dto.getId()).orElseGet(()->{
            StudentProfile sp1=new StudentProfile();

            User user=userRepository.findById(dto.getId()).orElseThrow(()->new RuntimeException("用户不存在"));
            sp1.setUser(user);
            return sp1;

        });
        sp.setDirections(dto.getDirections());
        sp.setName(dto.getName());
        sp.setIntroduction(dto.getIntroduction());
        sp.setLocation(dto.getLocation());
        sp.setSrole(dto.getSrole());

        saveStudent(sp);

        StudentResumeVO vo=new StudentResumeVO();
        vo.setId(dto.getId());
        vo.setName(dto.getName());
        vo.setIntroduction(dto.getIntroduction());
        vo.setLocation(dto.getLocation());
        vo.setSrole(dto.getSrole());
        vo.setDirections(dto.getDirections());
        return vo;
    }

    public StudentResumeVO show(Long id){
        StudentProfile sf= studentResumeRepository.findByUserId(id).orElse(null);
        StudentResumeVO vo=new StudentResumeVO();
        vo.setId(id);
        vo.setName(sf.getName());
        vo.setIntroduction(sf.getIntroduction());
        vo.setLocation(sf.getLocation());
        vo.setSrole(sf.getSrole());
        vo.setDirections(sf.getDirections());
        return vo;

    }
}
