package com.example.user.repository;

import com.example.user.entity.StudentProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

public interface StudentProfileRepository extends JpaRepository<StudentProfile,Long>, JpaSpecificationExecutor<StudentProfile> {
    List<StudentProfile> findByIdIn(List<Long> ids);
    Optional<StudentProfile> findByUserId(Long id);
}
