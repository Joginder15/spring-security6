package com.jk.spring_security6.filter;

import com.jk.spring_security6.auth.OTPAuthToken;
import com.jk.spring_security6.model.UserSecretKey;
import com.jk.spring_security6.repo.UserSecretKeyRepo;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Random;
import java.util.UUID;

public class UserPasswordAuthFilter  extends OncePerRequestFilter {

    private final AuthenticationManager manager;
    private final UserSecretKeyRepo userSecretKeyRepo;

    public UserPasswordAuthFilter(AuthenticationManager authenticationManager,
                                  UserSecretKeyRepo userSecretKeyRepo) {
        this.manager = authenticationManager;
        this.userSecretKeyRepo = userSecretKeyRepo;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        var uname = request.getHeader("uname");
        var password = request.getHeader("password");

        var key = request.getHeader("secret-key");

        if (key == null){
            // uid and password
            var a = new UsernamePasswordAuthenticationToken(uname, password);
            System.out.println(a.toString());
            var auth = manager.authenticate(a);

            // save generated key into db
            UserSecretKey secretKey = new UserSecretKey();
            secretKey.setKey((new Random().nextInt(999)*1000) + " ");
            secretKey.setUsername(uname);

            userSecretKeyRepo.save(secretKey);
        } else {
            // through the key
            var auth = manager.authenticate(new OTPAuthToken(uname, key));

            // generate a token
            response.setHeader("Authorization", UUID.randomUUID().toString());
        }
    }
}
