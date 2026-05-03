package com.example.edtech_voice.Service;

import com.example.edtech_voice.DTO.CourseRecommendation;
import com.example.edtech_voice.Entity.Recommendation;
import com.example.edtech_voice.Entity.UserProfile;
import com.example.edtech_voice.Repository.RecommendationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {
  private final RecommendationRepository recommendationRepo;

  public List<CourseRecommendation> recommend(UserProfile profile) {

    List<CourseRecommendation> list = new ArrayList<>();

    String domain = profile.getDomain();
    String level = profile.getExperienceLevel();

    // 🔥 RULE 1: AI / ML beginner
    if (domain != null
        && domain.toLowerCase().contains("ai")
        && level != null
        && level.toLowerCase().contains("beginner")) {

      list.add(
          new CourseRecommendation(
              1L, "Python for Beginners", "Start with Python before AI fundamentals"));

      list.add(
          new CourseRecommendation(2L, "Machine Learning Basics", "Intro course for AI beginners"));
    }

    // 🔥 RULE 2: Java + Spring Boot
    if (domain != null && domain.toLowerCase().contains("java")) {

      list.add(
          new CourseRecommendation(
              3L, "Spring Boot Masterclass", "Best for Java backend development"));

      list.add(
          new CourseRecommendation(
              4L, "REST API Development", "Core backend skill for Java developers"));
    }

    // 🔥 RULE 3: Default fallback
    if (list.isEmpty()) {
      list.add(
          new CourseRecommendation(
              5L, "Full Stack Development", "Good starting point for most learners"));
    }

    return list;
  }

  public void markAsSelected(Long CourseId, String SessionId) {
    Recommendation rec = recommendationRepo.findByCourseIdAndSessionId(CourseId, SessionId);

    rec.setSelected(true); // ✅ THIS is what you are missing

    recommendationRepo.save(rec);
  }
}
