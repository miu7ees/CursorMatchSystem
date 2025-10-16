package com.example.user.service;


import com.example.user.dto.TeacherResumeDTO;
import com.example.user.entity.Department;
import com.example.user.entity.Role;
import com.example.user.entity.TeacherProfile;
import com.example.user.entity.User;
import com.example.user.mq.config.DataSyncMessage;
import com.example.user.mq.producer.DataSyncProducer;
import com.example.user.repository.DepartmentRepository;
import com.example.user.repository.TeacherResumeRepository;
import com.example.user.repository.UserRepository;
import com.example.user.vo.TeacherResumeVO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TeacherResumeService {
    @Autowired
    private TeacherResumeRepository teacherResumeRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private DataSyncProducer dataSyncProducer;

    public TeacherResumeService(DataSyncProducer dataSyncProducer){
        this.dataSyncProducer=dataSyncProducer;
    }


    @Transactional
    public void saveTeacher(TeacherProfile tf){
        teacherResumeRepository.save(tf);
        dataSyncProducer.sendMessage(new DataSyncMessage(Role.TEACHER,tf.getId()));
    }

    public TeacherProfile update(TeacherResumeDTO dto){
        TeacherProfile tf=teacherResumeRepository.findByUserId(dto.getId()).orElseGet(()->{
            TeacherProfile tf1=new TeacherProfile();
            User user=userRepository.findById(dto.getId()).orElseThrow(()->new RuntimeException("用户不存在"));
             tf1.setUser(user);
             return tf1;
        });

       Department d=departmentRepository.findById(dto.getDepartmentId()).orElseThrow(()->new RuntimeException("查找部门失败"));
        tf.setDepartment(d);
        tf.setlocation(dto.getLocation());
        tf.setname(dto.getTeacherName());
        tf.setrequirement(dto.getRequirement());
        tf.setResearchFields(dto.getResearchFields());
        tf.setTrole(dto.getRole());
        tf.setOrientedPeople(dto.getOrientedPeople());

        saveTeacher(tf);

        return tf;
    }

    public TeacherResumeVO show(Long id){
        TeacherProfile tf= teacherResumeRepository.findByUserId(id).orElseThrow(()->new RuntimeException("未找到教师信息"));
        TeacherResumeVO vo=new TeacherResumeVO();
        vo.setTeacherId(tf.getId());
        vo.setTeacherName(tf.getname());
        vo.setResearchFields(tf.getResearchFields());
        vo.setRequirement(tf.getrequirement());
        vo.setOrientedPeople(tf.getOrientedPeople());
        vo.setDepartmentName(tf.getDepartment().getName());
        vo.setLocation(tf.getlocation());
        vo.setRole(tf.getTrole());

        return vo;

    }
}
