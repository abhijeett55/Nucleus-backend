package com.nucleus.authenticationservice.dto;

import jakarta.validation.constraints.*;

public record RegisterRequest (
    @NotBlank(message = "Name is requied")
    @Size(message = "Name must be atleast 2 characters")
    String name,

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email address")
    String email,

    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters")
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[0-9]).+$",message = "Password must contain at least one uppercase letter and one number")
    String password) {

}