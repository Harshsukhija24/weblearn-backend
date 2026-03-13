package com.weblearn.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

@Entity
public class MachineCodingChallenge {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @NotBlank
    private String level; // Easy, Medium, Hard

    private String imageUrl;

    @NotBlank
    private String type; // PRACTICE, SURPRISE_TEST

    // For HTML/CSS/JS challenges
    @Column(columnDefinition = "TEXT")
    private String expectedHtml;

    @Column(columnDefinition = "TEXT")
    private String expectedCss;

    @Column(columnDefinition = "TEXT")
    private String expectedJs;

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getExpectedHtml() { return expectedHtml; }
    public void setExpectedHtml(String expectedHtml) { this.expectedHtml = expectedHtml; }

    public String getExpectedCss() { return expectedCss; }
    public void setExpectedCss(String expectedCss) { this.expectedCss = expectedCss; }

    public String getExpectedJs() { return expectedJs; }
    public void setExpectedJs(String expectedJs) { this.expectedJs = expectedJs; }
}
