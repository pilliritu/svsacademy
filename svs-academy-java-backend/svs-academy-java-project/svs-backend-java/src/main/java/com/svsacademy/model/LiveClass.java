package com.svsacademy.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "live_classes")
@Getter
@Setter
@NoArgsConstructor
public class LiveClass {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String subject;

    @Column(nullable = false)
    private String date; // yyyy-MM-dd, kept as String to mirror the original front-end <input type=date>

    @Column(nullable = false)
    private String time;

    @Column(nullable = false)
    private String link;

    private LocalDateTime createdAt = LocalDateTime.now();
}
