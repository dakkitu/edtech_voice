package com.example.edtech_voice.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CourseRecommendation {
    private Long courseId;
    private String courseName;
    private String reason;
}
