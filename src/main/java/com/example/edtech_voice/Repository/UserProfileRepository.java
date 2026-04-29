package com.example.edtech_voice.Repository;

import com.example.edtech_voice.Entity.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UserProfileRepository extends JpaRepository<UserProfile, String> {
    UserProfile findBySessionId(String sessionId);

    @Query("SELECT u.domain, COUNT(u) FROM UserProfile u GROUP BY u.domain")
    List<Object[]> countByDomain();


}
