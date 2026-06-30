package com.campuspulse.backend.dto;

import java.util.List;

public class AiAnalysisResponse {

    private String sentiment;
    private List<String> areas;

    public AiAnalysisResponse() {
    }

    public String getSentiment() {
        return sentiment;
    }

    public void setSentiment(String sentiment) {
        this.sentiment = sentiment;
    }

    public List<String> getAreas() {
        return areas;
    }

    public void setAreas(List<String> areas) {
        this.areas = areas;
    }
}

