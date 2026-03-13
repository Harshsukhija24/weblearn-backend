package com.weblearn.backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.weblearn.backend.model.MachineCodingChallenge;
import com.weblearn.backend.repository.MachineCodingChallengeRepository;

@Service
public class MachineCodingService {
    
    @Autowired
    private MachineCodingChallengeRepository repository;

    public List<MachineCodingChallenge> getAllChallenges() {
        return repository.findAll();
    }

    public List<MachineCodingChallenge> getPracticeChallenges() {
        return repository.findByType("PRACTICE");
    }

    public List<MachineCodingChallenge> getSurpriseTests() {
        return repository.findByType("SURPRISE_TEST");
    }

    public Optional<MachineCodingChallenge> getChallengeById(Long id) {
        return repository.findById(id);
    }

    public MachineCodingChallenge saveChallenge(MachineCodingChallenge challenge) {
        return repository.save(challenge);
    }

    public void deleteChallenge(Long id) {
        repository.deleteById(id);
    }

    // Evaluate user's HTML/CSS/JS by analyzing expected code and creating dynamic criteria
    public String evaluateCode(String userHtml, String userCss, String userJs, String expectedHtml, String expectedCss, String expectedJs) {
        StringBuilder feedback = new StringBuilder();
        int score = 0;
        int totalChecks = 0;

        // Normalize strings
        String expectedHtmlLower = expectedHtml.toLowerCase();
        String userHtmlLower = userHtml.toLowerCase();
        String expectedCssLower = expectedCss.toLowerCase();
        String userCssLower = userCss.toLowerCase();
        String expectedJsLower = expectedJs.toLowerCase();
        String userJsLower = userJs.toLowerCase();

        // ===== ANALYZE EXPECTED CODE AND CREATE DYNAMIC CRITERIA =====
        
        // === HTML ANALYSIS - Check for all HTML elements used ===
        feedback.append("📋 Checking HTML Structure:\n");
        
        if (expectedHtmlLower.contains("<input")) {
            totalChecks++;
            if (userHtmlLower.contains("<input")) {
                feedback.append("  ✅ Input fields present\n");
                score++;
            } else {
                feedback.append("  ❌ Input fields missing\n");
            }
        }

        if (expectedHtmlLower.contains("<button")) {
            totalChecks++;
            if (userHtmlLower.contains("<button")) {
                feedback.append("  ✅ Buttons present\n");
                score++;
            } else {
                feedback.append("  ❌ Buttons missing\n");
            }
        }

        if (expectedHtmlLower.contains("<form")) {
            totalChecks++;
            if (userHtmlLower.contains("<form")) {
                feedback.append("  ✅ Forms present\n");
                score++;
            } else {
                feedback.append("  ❌ Forms missing\n");
            }
        }

        if (expectedHtmlLower.contains("<ul") || expectedHtmlLower.contains("<ol")) {
            totalChecks++;
            if (userHtmlLower.contains("<ul") || userHtmlLower.contains("<ol")) {
                feedback.append("  ✅ Lists present\n");
                score++;
            } else {
                feedback.append("  ❌ Lists missing\n");
            }
        }

        // === CSS ANALYSIS ===
        feedback.append("\n🎨 Checking CSS Styling:\n");
        
        if (expectedCssLower.contains("color") || expectedCssLower.contains("background")) {
            totalChecks++;
            if (userCssLower.contains("color") || userCssLower.contains("background")) {
                feedback.append("  ✅ Colors/backgrounds applied\n");
                score++;
            } else {
                feedback.append("  ❌ Colors/backgrounds missing\n");
            }
        }

        if (expectedCssLower.contains("margin") || expectedCssLower.contains("padding")) {
            totalChecks++;
            if (userCssLower.contains("margin") || userCssLower.contains("padding")) {
                feedback.append("  ✅ Spacing applied\n");
                score++;
            } else {
                feedback.append("  ❌ Spacing missing\n");
            }
        }

        if (expectedCssLower.contains("font-size") || expectedCssLower.contains("font-weight")) {
            totalChecks++;
            if (userCssLower.contains("font-size") || userCssLower.contains("font-weight")) {
                feedback.append("  ✅ Typography applied\n");
                score++;
            } else {
                feedback.append("  ❌ Typography missing\n");
            }
        }

        if (expectedCssLower.contains("flex") || expectedCssLower.contains("grid") || expectedCssLower.contains("display")) {
            totalChecks++;
            if (userCssLower.contains("flex") || userCssLower.contains("grid") || userCssLower.contains("display")) {
                feedback.append("  ✅ Layout styling applied\n");
                score++;
            } else {
                feedback.append("  ❌ Layout styling missing\n");
            }
        }

        // === JAVASCRIPT ANALYSIS ===
        feedback.append("\n⚙️ Checking JavaScript Logic:\n");

        if (expectedJsLower.contains("function") || expectedJsLower.contains("=>")) {
            totalChecks++;
            if (userJsLower.contains("function") || userJsLower.contains("=>")) {
                feedback.append("  ✅ Functions defined\n");
                score++;
            } else {
                feedback.append("  ❌ Functions missing\n");
            }
        }

        if (expectedJsLower.contains("addeventlistener") || expectedJsLower.contains(".on")) {
            totalChecks++;
            if (userJsLower.contains("addeventlistener") || userJsLower.contains(".on")) {
                feedback.append("  ✅ Event listeners implemented\n");
                score++;
            } else {
                feedback.append("  ❌ Event listeners missing\n");
            }
        }

        if (expectedJsLower.contains("innerhtml") || expectedJsLower.contains("textcontent")) {
            totalChecks++;
            if (userJsLower.contains("innerhtml") || userJsLower.contains("textcontent")) {
                feedback.append("  ✅ DOM manipulation present\n");
                score++;
            } else {
                feedback.append("  ❌ DOM manipulation missing\n");
            }
        }

        if (expectedJsLower.contains("if") || expectedJsLower.contains("else")) {
            totalChecks++;
            if (userJsLower.contains("if") || userJsLower.contains("else")) {
                feedback.append("  ✅ Conditional logic present\n");
                score++;
            } else {
                feedback.append("  ❌ Conditional logic missing\n");
            }
        }

        if (expectedJsLower.contains("for") || expectedJsLower.contains("while")) {
            totalChecks++;
            if (userJsLower.contains("for") || userJsLower.contains("while")) {
                feedback.append("  ✅ Loops implemented\n");
                score++;
            } else {
                feedback.append("  ❌ Loops missing\n");
            }
        }

        if (expectedJsLower.contains(".map") || expectedJsLower.contains(".filter") || expectedJsLower.contains(".reduce")) {
            totalChecks++;
            if (userJsLower.contains(".map") || userJsLower.contains(".filter") || userJsLower.contains(".reduce")) {
                feedback.append("  ✅ Array methods used\n");
                score++;
            } else {
                feedback.append("  ❌ Array methods missing\n");
            }
        }

        if (expectedJsLower.contains("classname") || expectedJsLower.contains("classlist")) {
            totalChecks++;
            if (userJsLower.contains("classname") || userJsLower.contains("classlist")) {
                feedback.append("  ✅ Class manipulation implemented\n");
                score++;
            } else {
                feedback.append("  ❌ Class manipulation missing\n");
            }
        }

        // Handle case where no checks were performed
        if (totalChecks == 0) {
            feedback.append("⚠️ No evaluation criteria found in expected code.\n");
            feedback.append("Please ensure the expected HTML/CSS/JS is properly uploaded.\n");
            return feedback.toString();
        }

        // Calculate percentage
        int percentage = (score * 100) / totalChecks;
        feedback.append("\n");
        feedback.append("=".repeat(50)).append("\n");
        feedback.append(String.format("📊 Final Score: %d/%d (%d%%)\n", score, totalChecks, percentage));
        feedback.append("=".repeat(50)).append("\n");
        
        if (percentage >= 90) {
            feedback.append("🌟 Perfect! Your implementation is excellent!\n");
        } else if (percentage >= 80) {
            feedback.append("✅ Excellent! Your implementation matches the expected output!\n");
        } else if (percentage >= 70) {
            feedback.append("👍 Good! Minor improvements needed.\n");
        } else if (percentage >= 60) {
            feedback.append("⚠️ Decent attempt! Several features are missing.\n");
        } else {
            feedback.append("❌ Keep trying! Review the requirements more carefully.\n");
        }

        return feedback.toString();
    }

    private int countOccurrences(String text, String substring) {
        int count = 0;
        int index = 0;
        while ((index = text.indexOf(substring, index)) != -1) {
            count++;
            index += substring.length();
        }
        return count;
    }
}
