package com.example.edtech_voice.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
@Entity
@Data
public class Conversation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sessionId;
    private String role; // USER / AI

    @Column(length = 2000)
    private String message;

    private LocalDateTime timestamp;

    @PrePersist
    public void init() {
        this.timestamp = LocalDateTime.now();
    }
}
