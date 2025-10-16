package com.example.user.service;

import com.example.user.dto.MessageDTO;
import com.example.user.entity.*;
import com.example.user.repository.*;
import com.example.user.vo.ConversationRecordVO;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class MessageService {
    private final MessageRepository messageRepository;
    private final ConversationRepository conversationRepository;
    private final UserRepository userRepository;
    private final StudentProfileRepository studentProfileRepository;
    private final TeacherProfileRepository teacherProfileRepository;


    MessageService(MessageRepository messageRepository, ConversationRepository conversationRepository, UserRepository userRepository, StudentProfileRepository studentProfileRepository, TeacherProfileRepository teacherProfileRepository) {this.messageRepository = messageRepository;this.conversationRepository = conversationRepository;this.userRepository = userRepository;this.studentProfileRepository = studentProfileRepository;this.teacherProfileRepository = teacherProfileRepository;}


    //获取会话
    public Conversation getOrCreateConversation(Long user1, Long user2){
        System.out.println("user1:::"+user1);
        System.out.println("user2:::"+user2);
        Long u1=Math.min(user1,user2);
        Long u2=Math.max(user1,user2);
        if(u1==u2){
            System.out.println("u1==u2");
            return null;
        }
        return conversationRepository.findConversationBetween(u1,u2)
                .orElseGet(()->{
                    Conversation conv=new Conversation();
                    conv.setUser1Id(u1);
                    conv.setUser2Id(u2);
                    conv.setUnread(false);
                    conv.setUpdateAt(LocalDateTime.now());
                    return conversationRepository.save(conv);
                });
    }

    //发送消息
    public Message sendMessage(MessageDTO dto){
        Conversation conv=conversationRepository.findById(dto.getConversationId()).orElseThrow(()->new RuntimeException("no"));

        Message msg=new Message();
        msg.setConversationId(conv.getId());
        msg.setSenderId(dto.getSenderId());
        msg.setReceiverId(dto.getReceiverId());
        msg.setContent(dto.getContent());
        msg.setCreatedAt(LocalDateTime.now());
        msg.setReadFlag(false);


        conv.setUpdateAt(LocalDateTime.now());
        conv.setLast_message(msg.getContent());
        conv.setUnread(true);
        conversationRepository.save(conv);
        return messageRepository.save(msg);
    }

    //查询会话消息
    public List<Message> getConversationMessages(Long conversationId){
        markAllRead(conversationId);
        Conversation c=conversationRepository.findById(conversationId).orElseThrow(()->new RuntimeException("error"));
        c.setUnread(false);
        conversationRepository.save(c);
        return messageRepository.findByConversationIdOrderByCreatedAtAsc(conversationId);
    }

    //获取未读消息
    public List<Message> getUnreadMessage(Long userId){
        return messageRepository.findByReceiverIdAndReadFlagFalse(userId);
    }

    //标记已读
    public void markRead(Long messageId){
        messageRepository.findById(messageId).ifPresent(msg->{
            msg.setReadFlag(true);
            messageRepository.save(msg);
        });
    }

    public void markAllRead(Long conversationId){
        List<Message> msgs=messageRepository.findByConversationId(conversationId);
        msgs.forEach(msg->{
            msg.setReadFlag(true);
            messageRepository.save(msg);
        });
    }
    @Transactional
    public void markConversationRead(Long conversationId,Long userId){
        List<Message> unreadMessages=messageRepository.findByConversationIdAndReceiverIdAndReadFlagFalse(conversationId,userId);

        for(Message msg:unreadMessages){
            msg.setReadFlag(true);
        }
        messageRepository.saveAll(unreadMessages);
    }

    public Page<ConversationRecordVO> getAllReadRecords(Long userId,Integer page,Integer pagesize){
        Pageable pageable= PageRequest.of(page-1,pagesize);
        Page<Conversation> cvs=conversationRepository.findByUser1IdOrUser2Id(userId,userId,pageable);//获取到和user1相关的全部对话信息
        return cvs.map(c->{
            ConversationRecordVO vo=new ConversationRecordVO();
            vo.setUser1Id(c.getUser1Id());
            vo.setUser2Id(c.getUser2Id());
            vo.setConversationId(c.getId());
            vo.setLastMessage(c.getLast_message());
            vo.setIsUnRead(c.isUnread());
            User u=userRepository.findById(c.getUser1Id()).orElseThrow(()->new RuntimeException("no"));
            if(u.getRole().getLabel().equals("学生")){
                Optional<TeacherProfile> t=teacherProfileRepository.findByUserId(c.getUser2Id());
//                t.isPresent()?vo.setDescription(t.get().getResearchFields()):vo.setDescription();
                if(t.isPresent()){
                    vo.setDescription(t.get().getResearchFields());
                    vo.setName(t.get().getname());
                }else{
                    vo.setDescription("");
                    vo.setName("");
                }
            } else{
                Optional<StudentProfile> s=studentProfileRepository.findByUserId(c.getUser2Id());
                if(s.isPresent()){
                    vo.setDescription(s.get().getDirections());
                    vo.setName(s.get().getName());
                }else{
                    vo.setDescription("");
                    vo.setName("");
                }
            }//获取到描述信息和消息记录对象名称
            return vo;
        });

    }

}
