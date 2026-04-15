package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "interviews")
@Data
public class Interview {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String candidateName;

    @Column(columnDefinition = "TEXT")
    private String userResponse;

    @Column(columnDefinition = "TEXT")
    private String aiFeedback;

    private int score;
    private LocalDateTime interviewDate = LocalDateTime.now();
}