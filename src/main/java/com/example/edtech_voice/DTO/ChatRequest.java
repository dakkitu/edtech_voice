package com.example.edtech_voice.DTO;

import lombok.Data;

@Data
public class ChatRequest {
    private String sessionId;
    private String message;
}
