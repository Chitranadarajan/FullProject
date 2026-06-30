package com.campuspulse.backend.dto;

public class FeedbackRequest {

    private String text;

    public FeedbackRequest() {
    }

    public FeedbackRequest(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}

