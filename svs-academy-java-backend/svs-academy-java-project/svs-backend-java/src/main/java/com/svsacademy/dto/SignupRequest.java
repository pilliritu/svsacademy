package com.svsacademy.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignupRequest {

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotBlank
    private String phone;

    @NotBlank @Email
    private String email;

    @NotBlank
    private String studentClass;

    @NotBlank
    private String mode;

    @NotBlank @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;
}
