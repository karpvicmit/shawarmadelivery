package com.karpenko.shawarmadelivery.presentation.service.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PhoneValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidPhone {
    String message() default "Invalid phone format. Please use format: +1234567890 or 1234567890";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
