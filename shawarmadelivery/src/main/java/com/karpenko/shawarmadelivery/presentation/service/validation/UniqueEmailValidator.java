package com.karpenko.shawarmadelivery.presentation.service.validation;

import com.karpenko.shawarmadelivery.presentation.service.UserService;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.stereotype.Component;

@Component
public class UniqueEmailValidator implements ConstraintValidator<UniqueEmail, String> {
    private final UserService userService;

    public UniqueEmailValidator(UserService userService) {
        this.userService = userService;
    }

    @Override
    public boolean isValid(String email, ConstraintValidatorContext context) {
        if (email == null) return true;
        try {
            userService.getUserByEmail(email);
            return false;
        } catch (Exception e) {
            return true;
        }
    }
}