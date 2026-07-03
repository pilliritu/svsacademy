package com.svsacademy.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * What the admin sees per student: profile details + login activity summary.
 * This is the "details of the students who has logged in" view.
 */
@Getter
@Setter
@AllArgsConstructor
public class StudentAdminView {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String studentClass;
    private String mode;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime lastLoginTime;
    private String lastLoginIp;
    private long totalLogins;
}
