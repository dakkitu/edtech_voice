package com.example.edtech_voice.Controller;

import com.example.edtech_voice.DTO.ChatRequest;
import com.example.edtech_voice.DTO.ChatResponse;
import com.example.edtech_voice.Entity.UserSession;
import com.example.edtech_voice.Repository.UserSessionRepository;
import com.example.edtech_voice.Service.ChatService;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class ChatController {
    private final ChatService chatService;
    private final UserSessionRepository sessionRepo;


    @PostMapping("/session")
    public UserSession createSession() {
        return sessionRepo.save(new UserSession());
    }

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest req) throws JsonProcessingException {
        return chatService.process(req);
    }

}
