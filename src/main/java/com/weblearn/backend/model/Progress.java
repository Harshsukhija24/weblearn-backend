package com.weblearn.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
public class Progress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private Integer xp;

    private String skill;

    @ManyToOne
    private User user;

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Integer getXp() { return xp; }
    public void setXp(Integer xp) { this.xp = xp; }
    public String getSkill() { return skill; }
    public void setSkill(String skill) { this.skill = skill; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}