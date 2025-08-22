package com.newsaggregator.service;

import com.newsaggregator.dto.UserPreference;
import com.newsaggregator.entity.User;
import com.newsaggregator.entity.UserPreferenceEntity;
import com.newsaggregator.repository.UserPreferenceRepository;
import com.newsaggregator.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserPreferenceService {

    private final UserPreferenceRepository preferenceRepository;
    private final UserRepository userRepository;

    public UserPreferenceService(UserPreferenceRepository preferenceRepository,
                                 UserRepository userRepository) {
        this.preferenceRepository = preferenceRepository;
        this.userRepository = userRepository;
    }

    public UserPreference getPreferences(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserPreferenceEntity preferenceEntity = preferenceRepository.findByUser(user)
                .orElseGet(() -> createDefaultPreferences(user));

        UserPreference preferences = new UserPreference();
        preferences.setCategories(preferenceEntity.getCategories());
        preferences.setSources(preferenceEntity.getSources());

        return preferences;
    }

    @Transactional
    public UserPreference updatePreferences(String username, UserPreference newPreferences) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserPreferenceEntity preferenceEntity = preferenceRepository.findByUser(user)
                .orElseGet(() -> {
                    UserPreferenceEntity newEntity = new UserPreferenceEntity();
                    newEntity.setUser(user);
                    return newEntity;
                });

        preferenceEntity.setCategories(newPreferences.getCategories());
        preferenceEntity.setSources(newPreferences.getSources());

        preferenceRepository.save(preferenceEntity);

        return newPreferences;
    }

    private UserPreferenceEntity createDefaultPreferences(User user) {
        UserPreferenceEntity defaultPreferences = new UserPreferenceEntity();
        defaultPreferences.setUser(user);
        // Set default categories and sources if needed
        return preferenceRepository.save(defaultPreferences);
    }
}