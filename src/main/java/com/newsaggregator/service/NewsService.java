package com.newsaggregator.service;

import com.newsaggregator.dto.NewsArticle;
import com.newsaggregator.dto.UserPreference;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;

@Service
public class NewsService {

    private final WebClient webClient;
    private final UserPreferenceService preferenceService;

    public NewsService(WebClient webClient, UserPreferenceService preferenceService) {
        this.webClient = webClient;
        this.preferenceService = preferenceService;
    }

    @Cacheable(value = "news", key = "#username")
    public List<NewsArticle> getPersonalizedNews(String username) {
        UserPreference preferences = preferenceService.getPreferences(username);

        if (preferences.getCategories().isEmpty() && preferences.getSources().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Please set your news preferences first");
        }

        List<NewsArticle> articles = new ArrayList<>();
        try {
            // Simulate fetching news - replace with actual API calls
            articles.addAll(fetchSampleNews());
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "Failed to fetch news from external sources");
        }

        return articles;
    }

    private List<NewsArticle> fetchSampleNews() {
        // Replace this with actual API calls to NewsAPI, GNews, etc.
        List<NewsArticle> sampleArticles = new ArrayList<>();

        NewsArticle article1 = new NewsArticle();
        article1.setTitle("Sample News Article 1");
        article1.setDescription("This is a sample news article description");
        article1.setUrl("https://example.com/article1");
        article1.setSource("Sample Source");
        article1.setCategory("technology");

        NewsArticle article2 = new NewsArticle();
        article2.setTitle("Sample News Article 2");
        article2.setDescription("Another sample news article description");
        article2.setUrl("https://example.com/article2");
        article2.setSource("Another Source");
        article2.setCategory("business");

        sampleArticles.add(article1);
        sampleArticles.add(article2);

        return sampleArticles;
    }

    public List<NewsArticle> searchNews(String username, String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Search keyword cannot be empty");
        }

        // Simulate search - replace with actual API calls
        return fetchSampleNews();
    }
}