package com.jk.spring_security6.repo;

import com.jk.spring_security6.model.UserSecretKey;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserSecretKeyRepo extends JpaRepository<UserSecretKey, Integer> {
    Optional<UserSecretKey> findByUsername(String uname);
}
