package com.newsaggregator.controller;

import com.newsaggregator.dto.UserPreference;
import com.newsaggregator.service.UserPreferenceService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/preferences")
public class PreferenceController {

    private final UserPreferenceService preferenceService;

    public PreferenceController(UserPreferenceService preferenceService) {
        this.preferenceService = preferenceService;
    }

    @GetMapping
    public ResponseEntity<UserPreference> getPreferences(Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(preferenceService.getPreferences(username));
    }

    @PutMapping
    public ResponseEntity<UserPreference> updatePreferences(
            @RequestBody UserPreference preferences,
            Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(preferenceService.updatePreferences(username, preferences));
    }
}