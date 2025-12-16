package com.jk.spring_security6.provider;

import com.jk.spring_security6.auth.UserPasswordAuthToken;
import com.jk.spring_security6.service.MyUserDetailsService;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class UserPasswordAuthProvider implements AuthenticationProvider {

    @Autowired
    public PasswordEncoder passwordEncoder;

    @Autowired
    MyUserDetailsService userDetailsService;

    @Override
    public @Nullable Authentication authenticate(Authentication authentication) throws AuthenticationException {

        // authenticate to authentication user request

        // throws Authentication

        // return null

        // fetch records from in memory db
        var user = userDetailsService.loadUserByUsername(authentication.getName());

        if (passwordEncoder.matches(authentication.getCredentials() + "", user.getPassword())){
            return new UserPasswordAuthToken(user.getUsername(),
                    user.getPassword(),
                    user.getAuthorities());
        }

        throw new BadCredentialsException("Failed authentication ??");
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return UserPasswordAuthToken.class.equals(authentication);
    }
}
