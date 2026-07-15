package com.loan.loan_processing_system.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class UserRequest {

    @NotBlank(message="Name is required")
    private String name;

    @Email(message="Invalid Email")
    private String email;

    @NotBlank(message="Password is required")
    private String password;

    @NotBlank(message="Role is required")
    private String role;

    // Generate Getter Setter
}