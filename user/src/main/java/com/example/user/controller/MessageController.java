package com.example.user.controller;

import com.example.user.dto.MessageDTO;
import com.example.user.dto.PageDTO;
import com.example.user.entity.Conversation;
import com.example.user.entity.Message;
import com.example.user.service.MessageService;
import com.example.user.vo.ApiResponse;
import com.example.user.vo.ConversationRecordVO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
public class MessageController {
    private final MessageService messageService;

    @GetMapping("/GetConversationId")
    public Long GetConversationId(@RequestParam Long senderId,@RequestParam Long receiverId){
        Conversation c= messageService.getOrCreateConversation(senderId,receiverId);
        return c.getId();
    }

    @PostMapping("/send")
    public Message sendMessage(@RequestBody MessageDTO messageDTO) {
        return messageService.sendMessage(messageDTO);
    }

    @GetMapping("/conversation/{conversationId}")
    public List<Message> getConversationMessages(@PathVariable Long conversationId) {
        return messageService.getConversationMessages(conversationId);
    }

    @GetMapping("/unread")
    public List<Message> getUnreadMessage(Principal principal) {
        Long userId=Long.valueOf(principal.getName());
        return messageService.getUnreadMessage(userId);
    }

    @GetMapping("/markAllRead")
    public void markAllRead(Long conversationId){
        messageService.markAllRead(conversationId);
    }
    //根据userid获取到相关的全部conversation，根据conversation的最后一条数据的read与否返回是否已读
    @GetMapping("/getAllReadRecords")
    public ApiResponse<PageDTO<ConversationRecordVO>> getAllRead(@RequestParam Long userId,@RequestParam Integer page,@RequestParam Integer pagesize){
        try{
            Page<ConversationRecordVO> result=messageService.getAllReadRecords(userId,page,pagesize);
            PageDTO<ConversationRecordVO> r=new PageDTO<>(result.getContent(),result.getTotalElements(),page,pagesize);
            return ApiResponse.success(r);
        }catch(Exception e){
            return ApiResponse.fail(e.getMessage());
        }
    }

    @PostMapping("/read/conversation/{conversationId}")
    public void markConversationRead(@PathVariable Long conversationId,Principal principal){
        Long userId=Long.valueOf(principal.getName());
        messageService.markConversationRead(conversationId,userId);
    }
}
