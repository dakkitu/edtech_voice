package com.example.edtech_voice.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Recommendation {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String sessionId;
  private String courseName;
  private Long courseId;

  @Column(length = 1000)
  private String reason;

  private boolean selected;
}
