package com.weblearn.backend.controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.weblearn.backend.model.MachineCodingChallenge;
import com.weblearn.backend.service.MachineCodingService;

@RestController
@RequestMapping("/api/machine-coding")
@CrossOrigin(origins = "http://localhost:5173")
public class MachineCodingController {

    @Autowired
    private MachineCodingService service;

    @GetMapping
    public ResponseEntity<List<MachineCodingChallenge>> getAllChallenges() {
        return ResponseEntity.ok(service.getAllChallenges());
    }

    @GetMapping("/practice")
    public ResponseEntity<List<MachineCodingChallenge>> getPracticeChallenges() {
        return ResponseEntity.ok(service.getPracticeChallenges());
    }

    @GetMapping("/surprise")
    public ResponseEntity<List<MachineCodingChallenge>> getSurpriseTests() {
        return ResponseEntity.ok(service.getSurpriseTests());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getChallengeById(@PathVariable Long id) {
        return service.getChallengeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<MachineCodingChallenge> createChallenge(@RequestBody MachineCodingChallenge challenge) {
        return ResponseEntity.ok(service.saveChallenge(challenge));
    }

    @PostMapping("/upload")
    public ResponseEntity<?> uploadChallengeWithFiles(
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam String level,
            @RequestParam String type,
            @RequestParam(required = false) String imageUrl,
            @RequestParam MultipartFile htmlFile,
            @RequestParam MultipartFile cssFile,
            @RequestParam MultipartFile jsFile) {
        try {
            String expectedHtml = new String(htmlFile.getBytes());
            String expectedCss = new String(cssFile.getBytes());
            String expectedJs = new String(jsFile.getBytes());

            MachineCodingChallenge challenge = new MachineCodingChallenge();
            challenge.setTitle(title);
            challenge.setDescription(description);
            challenge.setLevel(level);
            challenge.setType(type);
            challenge.setImageUrl(imageUrl != null ? imageUrl : "https://via.placeholder.com/300");
            challenge.setExpectedHtml(expectedHtml);
            challenge.setExpectedCss(expectedCss);
            challenge.setExpectedJs(expectedJs);

            MachineCodingChallenge saved = service.saveChallenge(challenge);
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "Challenge created successfully",
                    "challengeId", saved.getId()
            ));
        } catch (IOException e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", "Error reading files: " + e.getMessage()
            ));
        }
    }

    @PostMapping("/submit")
    public ResponseEntity<?> submitCode(@RequestBody Map<String, String> submission) {
        String userHtml = submission.get("html");
        String userCss = submission.get("css");
        String userJs = submission.get("js");
        String expectedHtml = submission.get("expectedHtml");
        String expectedCss = submission.get("expectedCss");
        String expectedJs = submission.get("expectedJs");
        
        String feedback = service.evaluateCode(userHtml, userCss, userJs, expectedHtml, expectedCss, expectedJs);
        return ResponseEntity.ok(Map.of("feedback", feedback, "success", true));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteChallenge(@PathVariable Long id) {
        try {
            service.deleteChallenge(id);
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "Challenge deleted successfully",
                    "id", id
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", "Error deleting challenge: " + e.getMessage()
            ));
        }
    }
}
