package com.svsacademy.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LiveClassRequest {
    @NotBlank
    private String subject;
    @NotBlank
    private String date;
    @NotBlank
    private String time;
    @NotBlank
    private String link;
}
