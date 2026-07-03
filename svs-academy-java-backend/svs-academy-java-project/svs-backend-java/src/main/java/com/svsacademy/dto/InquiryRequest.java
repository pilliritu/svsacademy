package com.svsacademy.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InquiryRequest {
    @NotBlank
    private String name;
    private String phone;
    private String course;
}
