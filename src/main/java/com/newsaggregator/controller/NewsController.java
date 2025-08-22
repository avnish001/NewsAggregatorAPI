package com.newsaggregator.controller;

import com.newsaggregator.dto.NewsArticle;
import com.newsaggregator.service.NewsService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/news")
public class NewsController {

    private final NewsService newsService;

    public NewsController(NewsService newsService) {
        this.newsService = newsService;
    }

    @GetMapping
    public ResponseEntity<List<NewsArticle>> getNews(Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(newsService.getPersonalizedNews(username));
    }

    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<NewsArticle>> searchNews(
            @PathVariable String keyword,
            Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(newsService.searchNews(username, keyword));
    }
}