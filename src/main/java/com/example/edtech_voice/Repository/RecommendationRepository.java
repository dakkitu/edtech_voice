package com.example.edtech_voice.Repository;

import com.example.edtech_voice.Entity.Recommendation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RecommendationRepository extends JpaRepository<Recommendation, Long> {
    List<Recommendation> findBySessionId(String sessionId);

    @Query("SELECT c.courseName, COUNT(c) FROM Recommendation c WHERE c.selected = true GROUP BY c.courseName")
    List<Object[]> findPopularCourses();
}
