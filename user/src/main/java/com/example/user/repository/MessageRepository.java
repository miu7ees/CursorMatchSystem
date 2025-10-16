package com.example.user.repository;

import com.example.user.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message,Long> {
    List<Message> findByConversationIdOrderByCreatedAtAsc(Long conversationId);
    List<Message> findByReceiverIdAndReadFlagFalse(Long receriverId);
    List<Message> findByConversationIdAndReceiverIdAndReadFlagFalse(Long conversationId, Long receiverId);
    List<Message> findByConversationId(Long conversationId);
}
