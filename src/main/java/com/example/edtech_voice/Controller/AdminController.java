package com.example.edtech_voice.Controller;

import com.example.edtech_voice.Service.AdminService;
import com.example.edtech_voice.Service.RecommendationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "http://localhost:4200")
public class AdminController {
    private final AdminService adminService;
    private final RecommendationService recommendationService;
    public AdminController(AdminService adminService, RecommendationService recommendationService) {
        this.adminService = adminService;
        this.recommendationService = recommendationService;
    }

    // 🔹 1. Stats API
    @GetMapping("/stats")
    public Map<String, Object> getStats() {
        return adminService.getStats();
    }

    // 🔹 2. Popular courses
    @GetMapping("/popular-courses")
    public List<Map<String, Object>> getPopularCourses() {
        return adminService.getPopularCourses();
    }

    // 🔹 3. Domain distribution
    @GetMapping("/domains")
    public List<Map<String, Object>> getDomainStats() {
        return adminService.getDomainStats();
    }

    @PostMapping("/select-course")
    public void selectCourse(@RequestParam Long courseId,@RequestParam String sessionId) {
        recommendationService.markAsSelected(courseId,sessionId);
    }
}
