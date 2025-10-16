package com.example.user.repository;

import com.example.user.entity.TeacherProfile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

public interface TeacherProfileRepository extends JpaRepository<TeacherProfile,Long>, JpaSpecificationExecutor<TeacherProfile> {
    //可以使用JpaSpecificationExecutor实现动态查询
    Page<TeacherProfile> findByDepartment_Name(String name, Pageable pageable);
    List<TeacherProfile> findByIdIn(List<Long> ids);
    Optional<TeacherProfile> findByUserId(Long userId);
}
