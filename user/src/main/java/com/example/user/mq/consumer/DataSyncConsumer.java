package com.example.user.mq.consumer;


import com.example.user.entity.Role;
import com.example.user.mq.config.DataSyncMessage;
import com.example.user.mq.config.MqConfig;
import com.example.user.repository.StudentResumeRepository;
import com.example.user.repository.TeacherProfileRepository;
import com.example.user.search.entity.StudentProfileIndex;
import com.example.user.search.entity.TeacherProfileIndex;
import com.example.user.search.entity.TeacherProfileIndex;
import com.example.user.search.repository.StudentProfileSearchRepository;
import com.example.user.search.repository.TeacherProfileSearchRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class DataSyncConsumer {
    private final TeacherProfileRepository teacherProfileRepository;
    private final StudentResumeRepository studentResumeRepository;
    private final TeacherProfileSearchRepository teacherProfileSearchRepository;
    private final StudentProfileSearchRepository studentProfileSearchRepository;

    public DataSyncConsumer(TeacherProfileRepository tpr,StudentResumeRepository srr,TeacherProfileSearchRepository tpsr,StudentProfileSearchRepository spsr){
        this.teacherProfileRepository = tpr;
        this.studentResumeRepository = srr;
        this.teacherProfileSearchRepository = tpsr;
        this.studentProfileSearchRepository = spsr;
    }

    @RabbitListener(queues=MqConfig.QUEUE)
    public void handleMessage(DataSyncMessage message){
        if(Role.TEACHER.equals(message.getType())){
            teacherProfileRepository.findById(message.getId()).ifPresent(tp-> {
                        TeacherProfileIndex idx = new TeacherProfileIndex();
                        idx.setId(tp.getId());
                        idx.setName(tp.getname());
                        idx.setResearchFields(tp.getResearchFields());
                        idx.setRequirement(tp.getrequirement());
                        idx.setLocation(tp.getlocation());
                        teacherProfileSearchRepository.save(idx);
                    }
                    );
        } else if (Role.STUDENT.equals(message.getType())){
            studentResumeRepository.findById(message.getId()).ifPresent(sp->{
                StudentProfileIndex idx=new StudentProfileIndex();
                idx.setId(sp.getId());
                idx.setName(sp.getName());
                idx.setIntroduction(sp.getIntroduction());
                idx.setLocation(sp.getLocation());
                idx.setDirections(sp.getDirections());
                studentProfileSearchRepository.save(idx);
            });
        }
    }

}
