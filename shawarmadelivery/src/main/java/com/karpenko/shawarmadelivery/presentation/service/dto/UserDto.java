package com.karpenko.shawarmadelivery.presentation.service.dto;

import com.karpenko.shawarmadelivery.presentation.service.validation.UniqueEmail;
import com.karpenko.shawarmadelivery.presentation.service.validation.ValidPhone;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class UserDto {
    private Long id;

    @NotBlank(message = "Name required")
    private String name;

    @UniqueEmail
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "Password required")
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=]).{8,}$",
            message = "Password must contain at least 8 characters, " +
                    "one uppercase, one lowercase, one digit and one special character")
    private String password;

    private String confirmPassword;

    @Pattern(regexp = "^@?[a-zA-Z0-9_]{5,32}$",
            message = "Invalid telegram username (5-32 characters)")
    private String telegram;

    @NotBlank(message = "Phone required")
    @ValidPhone
    private String phone;

    @NotBlank(message = "Address required")
    private String address;
}
