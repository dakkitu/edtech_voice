package com.example.edtech_voice.Controller;

import com.example.edtech_voice.Service.AdminService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "http://localhost:4200")
public class AdminController {
    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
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
}
