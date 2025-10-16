package com.example.user.repository;


import com.example.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuthRepository extends JpaRepository<User,Long> {
    Optional<User> findByAccount(String account);
    Optional<User> findByEmail(String email);
    Optional<User> findByTelephone(String telephone);
}
