package com.example.edtech_voice.Repository;

import com.example.edtech_voice.Entity.UserSession;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserSessionRepository extends JpaRepository<UserSession, String> {
}
