package com.weblearn.backend.controller;

import com.weblearn.backend.model.Project;
import com.weblearn.backend.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    @Autowired
    private ProjectService projectService;

    @GetMapping("/{userId}")
    public List<Project> getProjects(@PathVariable Long userId) {
        return projectService.getAllByUser(userId);
    }

    @PostMapping
    public Project createProject(@RequestBody Project project) {
        return projectService.save(project);
    }
}