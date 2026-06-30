package com.campuspulse.backend.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "feedback_analysis")
public class FeedbackAnalysis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20)
    private String sentiment;

    @Column(nullable = false, length = 50)
    private String area;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    public FeedbackAnalysis() {
    }

    public FeedbackAnalysis(String sentiment, String area, LocalDateTime createdAt) {
        this.sentiment = sentiment;
        this.area = area;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getSentiment() {
        return sentiment;
    }

    public void setSentiment(String sentiment) {
        this.sentiment = sentiment;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}

