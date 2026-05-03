package com.karpenko.shawarmadelivery.presentation.service.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PhoneValidator implements ConstraintValidator<ValidPhone, String> {
    private static final String PHONE_PATTERN = "^\\+?[1-9]\\d{1,14}$";

    @Override
    public boolean isValid(String phone, ConstraintValidatorContext context) {
        if (phone == null || phone.isEmpty()) {
            return true; // Let @NotBlank handle empty validation
        }
        return phone.matches(PHONE_PATTERN);
    }
}
