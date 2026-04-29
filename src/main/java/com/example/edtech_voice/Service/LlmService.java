package com.example.edtech_voice.Service;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Service
public class LlmService {
    private final String API_KEY = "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";

    public String callLLM(List<Map<String, String>> messages) {

        RestTemplate restTemplate = new RestTemplate();

        String url = "https://api.groq.com/openai/v1/chat/completions";

        Map<String, Object> body = new HashMap<>();
        body.put("model", "llama-3.1-8b-instant");
        body.put("messages", messages);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(API_KEY);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

        ResponseEntity<Map> response =
                restTemplate.postForEntity(url, request, Map.class);
//        System.out.println(response.getBody());
        Map choice = (Map)((List)response.getBody().get("choices")).get(0);
        Map message = (Map) choice.get("message");
//        System.out.println(message.get("content"));
        return message.get("content").toString();
    }
}
