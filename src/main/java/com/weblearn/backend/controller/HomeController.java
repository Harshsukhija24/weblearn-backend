package com.weblearn.backend.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/home")
@CrossOrigin(origins = "http://localhost:5173")
public class HomeController {

    @GetMapping
    public ResponseEntity<Map<String, Object>> getHomeData() {
        // Mock data for home page (recent activity, etc.)
        Map<String, Object> data = Map.of(
            "recentActivity", "User completed challenge X",
            "stats", Map.of("challenges", 10, "xp", 500)
        );
        return ResponseEntity.ok(data);
    }
}