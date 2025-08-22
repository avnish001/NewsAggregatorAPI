package com.newsaggregator.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "user_preferences")
public class UserPreferenceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ElementCollection
    @CollectionTable(name = "preferred_categories", joinColumns = @JoinColumn(name = "preference_id"))
    @Column(name = "category")
    private Set<String> categories = new HashSet<>();

    @ElementCollection
    @CollectionTable(name = "preferred_sources", joinColumns = @JoinColumn(name = "preference_id"))
    @Column(name = "source")
    private Set<String> sources = new HashSet<>();

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Set<String> getCategories() { return categories; }
    public void setCategories(Set<String> categories) { this.categories = categories; }

    public Set<String> getSources() { return sources; }
    public void setSources(Set<String> sources) { this.sources = sources; }
}