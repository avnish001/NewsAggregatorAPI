package com.newsaggregator.dto;

import java.util.Set;

public class UserPreference {
    private Set<String> categories;
    private Set<String> sources;

    // Getters and setters

    public Set<String> getCategories() {
        return categories;
    }

    public void setCategories(Set<String> categories) {
        this.categories = categories;
    }

    public Set<String> getSources() {
        return sources;
    }

    public void setSources(Set<String> sources) {
        this.sources = sources;
    }
}