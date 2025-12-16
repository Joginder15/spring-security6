package com.jk.spring_security6.provider;

import com.jk.spring_security6.auth.OTPAuthToken;
import com.jk.spring_security6.repo.UserSecretKeyRepo;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class OTPAuthProvider implements AuthenticationProvider {

    @Autowired
    UserSecretKeyRepo secretKeyRepo;


    @Override
    public @Nullable Authentication authenticate(Authentication authentication) throws AuthenticationException {
        var user = secretKeyRepo.findByUsername(authentication.getName());

        if (user.isPresent()){
            return new OTPAuthToken(
                    authentication.getName(),
                    authentication.getCredentials(),
                    List.of(() -> "read")
            );
        }

        throw new BadCredentialsException("Failed Secret-key Authentication ??");
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return OTPAuthToken.class.equals(authentication);
    }
}
