package com.example.edtech_voice.Repository;

import com.example.edtech_voice.Entity.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ConversationRepository extends JpaRepository<Conversation,Long> {
    List<Conversation> findBySessionId(String sessionId);
}
