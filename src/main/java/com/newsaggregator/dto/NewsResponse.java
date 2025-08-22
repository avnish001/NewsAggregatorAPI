package com.newsaggregator.dto;

import java.util.List;

public class NewsResponse {
    private List<NewsArticle> articles;
    private int totalResults;
    private String status;

    // Constructors
    public NewsResponse() {}

    public NewsResponse(List<NewsArticle> articles, int totalResults, String status) {
        this.articles = articles;
        this.totalResults = totalResults;
        this.status = status;
    }

    // Getters and setters
    public List<NewsArticle> getArticles() {
        return articles;
    }

    public void setArticles(List<NewsArticle> articles) {
        this.articles = articles;
    }

    public int getTotalResults() {
        return totalResults;
    }

    public void setTotalResults(int totalResults) {
        this.totalResults = totalResults;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}