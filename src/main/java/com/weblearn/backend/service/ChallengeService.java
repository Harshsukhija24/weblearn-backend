package com.weblearn.backend.service;

import com.weblearn.backend.model.Challenge;
import com.weblearn.backend.repository.ChallengeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChallengeService {
    @Autowired
    private ChallengeRepository challengeRepository;

    public List<Challenge> getAllByUser(Long userId) {
        return challengeRepository.findByUserId(userId);
    }

    public Challenge save(Challenge challenge) {
        return challengeRepository.save(challenge);
    }
}