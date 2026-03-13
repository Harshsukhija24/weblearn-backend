package com.weblearn.backend.controller;

import com.weblearn.backend.model.Settings;
import com.weblearn.backend.service.SettingsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/settings")
public class SettingsController {
    @Autowired
    private SettingsService settingsService;

    @GetMapping("/{userId}")
    public Settings getSettings(@PathVariable Long userId) {
        return settingsService.getByUser(userId);
    }

    @PostMapping
    public Settings updateSettings(@RequestBody Settings settings) {
        return settingsService.save(settings);
    }
}