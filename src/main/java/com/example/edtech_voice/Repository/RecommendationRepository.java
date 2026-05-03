package com.example.edtech_voice.Repository;

import com.example.edtech_voice.Entity.Recommendation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RecommendationRepository extends JpaRepository<Recommendation, Long> {
  Recommendation findBySessionId(String sessionId);

  void deleteBySessionId(String sessionId);

  Recommendation findByCourseIdAndSessionId(Long CourseId, String SessionId);

  @Query(
      "SELECT c.courseName, COUNT(c) FROM Recommendation c WHERE c.selected = true GROUP BY c.courseName")
  List<Object[]> findPopularCourses();

  @Query("SELECT COUNT(r) FROM Recommendation r WHERE r.selected = true")
  Long getCompletedUsers();

  @Query("SELECT COUNT(r) FROM Recommendation r")
  Long getTotalUsers();

}
