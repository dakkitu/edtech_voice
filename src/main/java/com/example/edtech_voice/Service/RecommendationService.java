package com.example.edtech_voice.Service;

import com.example.edtech_voice.DTO.CourseRecommendation;
import com.example.edtech_voice.Entity.UserProfile;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class RecommendationService {

    public List<CourseRecommendation> recommend(UserProfile profile) {

        List<CourseRecommendation> list = new ArrayList<>();

        String domain = profile.getDomain();
        String level = profile.getExperienceLevel();

        // 🔥 RULE 1: AI / ML beginner
        if (domain != null && domain.toLowerCase().contains("ai")
                && level != null && level.toLowerCase().contains("beginner")) {

            list.add(new CourseRecommendation(
                    "Python for Beginners",
                    "Start with Python before AI fundamentals"
            ));

            list.add(new CourseRecommendation(
                    "Machine Learning Basics",
                    "Intro course for AI beginners"
            ));
        }

        // 🔥 RULE 2: Java + Spring Boot
        if (domain != null && domain.toLowerCase().contains("java")) {

            list.add(new CourseRecommendation(
                    "Spring Boot Masterclass",
                    "Best for Java backend development"
            ));

            list.add(new CourseRecommendation(
                    "REST API Development",
                    "Core backend skill for Java developers"
            ));
        }

        // 🔥 RULE 3: Default fallback
        if (list.isEmpty()) {
            list.add(new CourseRecommendation(
                    "Full Stack Development",
                    "Good starting point for most learners"
            ));
        }

        return list;
    }
}