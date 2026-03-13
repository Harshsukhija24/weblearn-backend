package com.weblearn.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.weblearn.backend.model.MachineCodingChallenge;

public interface MachineCodingChallengeRepository extends JpaRepository<MachineCodingChallenge, Long> {
    List<MachineCodingChallenge> findByType(String type);
}
