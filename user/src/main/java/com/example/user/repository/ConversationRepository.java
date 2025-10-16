package com.example.user.repository;

import com.example.user.entity.Conversation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ConversationRepository extends JpaRepository<Conversation,Long> {
    Optional<Conversation> findByUser1IdAndUser2Id(Long user1Id, Long user2Id);
    Page<Conversation> findByUser1IdOrUser2Id(Long user1Id, Long user2Id,Pageable pageable);
    @Query("SELECT c FROM Conversation c WHERE (c.user1Id=:u1 AND c.user2Id=:u2) OR (c.user1Id=:u2 AND c.user2Id=:u1)")
    Optional<Conversation> findConversationBetween(Long u1,Long u2);
}
