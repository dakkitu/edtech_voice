package com.example.edtech_voice.Service;

import com.example.edtech_voice.Repository.ConversationRepository;
import com.example.edtech_voice.Repository.RecommendationRepository;
import com.example.edtech_voice.Repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AdminService {
    private final UserProfileRepository profileRepo;
    private final ConversationRepository conversationRepo;
    private final RecommendationRepository recommendationRepo;

    // 🔹 1. Stats
    public Map<String, Object> getStats() {

        Map<String, Object> stats = new HashMap<>();

        long totalUsers = recommendationRepo.getTotalUsers();
        long totalRecommendations = recommendationRepo.count();

        long completedProfiles = recommendationRepo.getCompletedUsers();

        double completionRate = totalUsers == 0 ? 0 :
                (double) completedProfiles / totalUsers;

        long totalConversations = conversationRepo.count();

        // Drop-off = users without completed profile
        double dropOffRate = totalUsers == 0 ? 0 :
                (double) (totalUsers - completedProfiles) / totalUsers;

        stats.put("totalUsers", totalUsers);
        stats.put("totalRecommendations", totalRecommendations);
        stats.put("completionRate", completionRate);
        stats.put("dropOffRate", dropOffRate);
        stats.put("totalConversations", totalConversations);

        return stats;
    }

    // 🔹 2. Popular Courses
    public List<Map<String, Object>> getPopularCourses() {

        List<Object[]> results = recommendationRepo.findPopularCourses();

        List<Map<String, Object>> response = new ArrayList<>();

        for (Object[] row : results) {
            Map<String, Object> map = new HashMap<>();
            map.put("name", row[0]);   // course name
            map.put("count", row[1]);  // selection count
            response.add(map);
        }

        return response;
    }

    // 🔹 3. Domain Distribution
    public List<Map<String, Object>> getDomainStats() {

        List<Object[]> results = profileRepo.countByDomain();

        List<Map<String, Object>> response = new ArrayList<>();

        for (Object[] row : results) {
            Map<String, Object> map = new HashMap<>();
            map.put("domain", row[0]);
            map.put("count", row[1]);
            response.add(map);
        }

        return response;
    }
    // 🔹 4. All Courses
    public List<Map<String, Object>> getAllCourses() {

        List<Object[]> results = recommendationRepo.findPopularCourses();

        List<Map<String, Object>> response = new ArrayList<>();

        for (Object[] row : results) {
            Map<String, Object> map = new HashMap<>();
            map.put("name", row[0]);   // course name
            map.put("count", row[1]);  // selection count
            response.add(map);
        }

        return response;
    }
}
