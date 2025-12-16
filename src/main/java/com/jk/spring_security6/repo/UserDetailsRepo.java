package com.jk.spring_security6.repo;

import com.jk.spring_security6.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserDetailsRepo extends JpaRepository<User, Integer> {

    Optional<User> findByUsername(String username);
}
