package com.campuspulse.backend.service;

import com.campuspulse.backend.dto.AiAnalysisResponse;
import com.campuspulse.backend.dto.AdminOverviewResponse;
import com.campuspulse.backend.repository.FeedbackAnalysisRepository;
import com.campuspulse.backend.model.FeedbackAnalysis;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class FeedbackService {

    private final RestTemplate restTemplate;
    private final FeedbackAnalysisRepository repository;

    @Value("${ai.service.url:http://localhost:5000/analyze}")
    private String aiServiceUrl;

    public FeedbackService(RestTemplate restTemplate, FeedbackAnalysisRepository repository) {
        this.restTemplate = restTemplate;
        this.repository = repository;
    }

    public void handleFeedback(String text) {
        if (text == null || text.trim().isEmpty()) {
            return;
        }

        Map<String, String> payload = new HashMap<>();
        payload.put("text", text);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Map<String, String>> requestEntity = new HttpEntity<>(payload, headers);

        ResponseEntity<AiAnalysisResponse> responseEntity =
                restTemplate.exchange(aiServiceUrl, HttpMethod.POST, requestEntity, AiAnalysisResponse.class);

        AiAnalysisResponse body = responseEntity.getBody();
        if (body == null || body.getSentiment() == null || body.getAreas() == null) {
            return;
        }

        LocalDateTime now = LocalDateTime.now();
        for (String area : body.getAreas()) {
            FeedbackAnalysis analysis = new FeedbackAnalysis(body.getSentiment(), area, now);
            repository.save(analysis);
        }
    }

    public AdminOverviewResponse getOverview() {
        Map<String, Long> sentimentCounts = new HashMap<>();
        Map<String, Long> areaCounts = new HashMap<>();

        List<Object[]> bySentiment = repository.countBySentiment();
        for (Object[] row : bySentiment) {
            String key = (String) row[0];
            Long count = (Long) row[1];
            sentimentCounts.put(key, count);
        }

        List<Object[]> byArea = repository.countByArea();
        for (Object[] row : byArea) {
            String key = (String) row[0];
            Long count = (Long) row[1];
            areaCounts.put(key, count);
        }

        return new AdminOverviewResponse(sentimentCounts, areaCounts);
    }
}

