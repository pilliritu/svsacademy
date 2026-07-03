package com.svsacademy.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TeacherRequest {
    @NotBlank
    private String name;
    private String qualification;
}
