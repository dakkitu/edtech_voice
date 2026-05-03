package com.example.edtech_voice.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class UserProfile {
    @Id
    private String sessionId;

    private String education;
    private String domain;
    private String experienceLevel;
    private String careerGoal;
}
