package com.svsacademy.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RecordingRequest {
    @NotBlank
    private String subject;
    @NotBlank
    private String title;
    @NotBlank
    private String date;
    @NotBlank
    private String link;
}
