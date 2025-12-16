package com.jk.spring_security6.config;

import com.jk.spring_security6.filter.UserPasswordAuthFilter;
import com.jk.spring_security6.provider.OTPAuthProvider;
import com.jk.spring_security6.provider.UserPasswordAuthProvider;
import com.jk.spring_security6.repo.UserSecretKeyRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

@Configuration
public class AppConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity,
                                                   AuthenticationManager authenticationManager,
                                                   UserSecretKeyRepo userSecretKeyRepo)
            throws Exception{

        UserPasswordAuthFilter filter = new UserPasswordAuthFilter(authenticationManager, userSecretKeyRepo);

        httpSecurity
                .csrf(csrf -> csrf.disable())
                .addFilterAfter(filter, BasicAuthenticationFilter.class);

        return httpSecurity.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            HttpSecurity http,
            UserPasswordAuthProvider userPasswordAuthProvider,
            OTPAuthProvider otpAuthProvider
    ) throws Exception {

        AuthenticationManagerBuilder builder =
                http.getSharedObject(AuthenticationManagerBuilder.class);

        builder.authenticationProvider(userPasswordAuthProvider)
                .authenticationProvider(otpAuthProvider);

        return builder.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return NoOpPasswordEncoder.getInstance();
    }

}
