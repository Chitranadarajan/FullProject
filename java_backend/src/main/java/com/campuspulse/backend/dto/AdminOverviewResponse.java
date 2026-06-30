package com.campuspulse.backend.dto;

import java.util.Map;

public class AdminOverviewResponse {

    private Map<String, Long> sentimentCounts;
    private Map<String, Long> areaCounts;

    public AdminOverviewResponse() {
    }

    public AdminOverviewResponse(Map<String, Long> sentimentCounts, Map<String, Long> areaCounts) {
        this.sentimentCounts = sentimentCounts;
        this.areaCounts = areaCounts;
    }

    public Map<String, Long> getSentimentCounts() {
        return sentimentCounts;
    }

    public void setSentimentCounts(Map<String, Long> sentimentCounts) {
        this.sentimentCounts = sentimentCounts;
    }

    public Map<String, Long> getAreaCounts() {
        return areaCounts;
    }

    public void setAreaCounts(Map<String, Long> areaCounts) {
        this.areaCounts = areaCounts;
    }
}

