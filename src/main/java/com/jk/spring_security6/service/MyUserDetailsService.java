package com.jk.spring_security6.service;

import com.jk.spring_security6.model.SecureUser;
import com.jk.spring_security6.model.User;
import com.jk.spring_security6.repo.UserDetailsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    UserDetailsRepo userDetailsRepo;

    @Override
    public UserDetails loadUserByUsername(String username) {
        Optional<User> user = userDetailsRepo.findByUsername(username);
        User u = user.orElseThrow(() -> new UsernameNotFoundException("User not found"));

        System.out.println(u.toString());
        return new SecureUser(u);
    }
}
