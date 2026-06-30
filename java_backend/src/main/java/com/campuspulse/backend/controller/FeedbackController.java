package com.campuspulse.backend.controller;

import com.campuspulse.backend.dto.AdminOverviewResponse;
import com.campuspulse.backend.dto.FeedbackRequest;
import com.campuspulse.backend.service.FeedbackService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class FeedbackController {

    private final FeedbackService feedbackService;

    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    @PostMapping("/feedback")
    public ResponseEntity<?> submitFeedback(@RequestBody FeedbackRequest request) {
        feedbackService.handleFeedback(request.getText());
        // Do NOT return analysis to the student
        return ResponseEntity.ok().body("{\"message\":\"Feedback received. Thank you!\"}");
    }

    @GetMapping("/admin/overview")
    public AdminOverviewResponse getOverview() {
        return feedbackService.getOverview();
    }
}

