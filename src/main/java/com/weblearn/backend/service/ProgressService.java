package com.weblearn.backend.service;

import com.weblearn.backend.model.Progress;
import com.weblearn.backend.repository.ProgressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProgressService {
    @Autowired
    private ProgressRepository progressRepository;

    public List<Progress> getAllByUser(Long userId) {
        return progressRepository.findByUserId(userId);
    }

    public Progress save(Progress progress) {
        return progressRepository.save(progress);
    }
}