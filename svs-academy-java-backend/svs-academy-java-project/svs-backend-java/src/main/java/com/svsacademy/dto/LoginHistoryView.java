package com.svsacademy.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class LoginHistoryView {
    private Long id;
    private String studentName;
    private String studentEmail;
    private LocalDateTime loginTime;
    private String ipAddress;
    private String userAgent;
    private boolean success;
}
