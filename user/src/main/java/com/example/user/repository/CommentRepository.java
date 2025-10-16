package com.example.user.repository;

import com.example.user.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment,Long> {
    List<Comment> findByTeacherIdOrderByCreateTimeDesc(Long teacherId);
}
