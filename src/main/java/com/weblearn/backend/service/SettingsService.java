package com.weblearn.backend.service;

import com.weblearn.backend.model.Settings;
import com.weblearn.backend.repository.SettingsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SettingsService {
    @Autowired
    private SettingsRepository settingsRepository;

    public Settings getByUser(Long userId) {
        return settingsRepository.findByUserId(userId);
    }

    public Settings save(Settings settings) {
        return settingsRepository.save(settings);
    }
}