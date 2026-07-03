package com.svsacademy.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * One row per login attempt on the student login page.
 * This is what powers the admin "who has logged in" view.
 */
@Entity
@Table(name = "login_history")
@Getter
@Setter
@NoArgsConstructor
public class LoginHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    private Student student; // null if login attempt used an email that doesn't exist

    /** Stored even for failed attempts / unknown emails, so admin can see attempted logins too. */
    @Column(nullable = false)
    private String emailAttempted;

    @Column(nullable = false)
    private LocalDateTime loginTime = LocalDateTime.now();

    private String ipAddress;

    @Column(length = 500)
    private String userAgent;

    @Column(nullable = false)
    private boolean success;
}
