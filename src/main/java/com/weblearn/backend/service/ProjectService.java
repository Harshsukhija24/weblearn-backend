package com.weblearn.backend.service;

import com.weblearn.backend.model.Project;
import com.weblearn.backend.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {
    @Autowired
    private ProjectRepository projectRepository;

    public List<Project> getAllByUser(Long userId) {
        return projectRepository.findByUserId(userId);
    }

    public Project save(Project project) {
        return projectRepository.save(project);
    }
}