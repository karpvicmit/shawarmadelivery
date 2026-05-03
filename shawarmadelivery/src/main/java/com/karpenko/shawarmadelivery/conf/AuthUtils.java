package com.karpenko.shawarmadelivery.conf;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AuthUtils {
    private final PasswordEncoder bcryptEncoder;

    public AuthUtils(PasswordEncoder passwordEncoder) {
        this.bcryptEncoder = passwordEncoder;
    }

    public String encodePassword(String password) {
        return bcryptEncoder.encode(password);
    }

    public boolean checkPassword(String password, String encodedPassword) {
        return bcryptEncoder.matches(password, encodedPassword);
    }

    public boolean matchesPassword(String password, String encodedPassword) {
        return bcryptEncoder.matches(password, encodedPassword);
    }

    public  boolean authenticate(String password, String encodedPassword) {
        return bcryptEncoder.matches(password, encodedPassword);
    }
}
