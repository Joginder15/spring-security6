package com.jk.spring_security6.auth;

import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

public class UserPasswordAuthToken extends UsernamePasswordAuthenticationToken {
    public UserPasswordAuthToken(@Nullable Object principal, @Nullable Object credentials) {
        super(principal, credentials);
    }

    public UserPasswordAuthToken(Object principal, @Nullable Object credentials, Collection<? extends GrantedAuthority> authorities) {
        super(principal, credentials, authorities);
    }
}
