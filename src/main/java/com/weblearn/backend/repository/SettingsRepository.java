package com.weblearn.backend.repository;

import com.weblearn.backend.model.Settings;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SettingsRepository extends JpaRepository<Settings, Long> {
    Settings findByUserId(Long userId);
}