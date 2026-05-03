package com.example.edtech_voice.Service;

import com.example.edtech_voice.DTO.ChatRequest;
import com.example.edtech_voice.DTO.ChatResponse;
import com.example.edtech_voice.DTO.CourseRecommendation;
import com.example.edtech_voice.Entity.Conversation;
import com.example.edtech_voice.Entity.Recommendation;
import com.example.edtech_voice.Entity.UserProfile;
import com.example.edtech_voice.Repository.ConversationRepository;
import com.example.edtech_voice.Repository.RecommendationRepository;
import com.example.edtech_voice.Repository.UserProfileRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
@Transactional
@Service
@RequiredArgsConstructor
public class ChatService {
  private final ConversationRepository conversationRepo;
  private final UserProfileRepository profileRepo;
  private final RecommendationRepository recommendationRepo;
  private final LlmService llmService;
  private final RecommendationService recommendationService;

  public ChatResponse process(ChatRequest req) throws JsonProcessingException {

    // 1. Save user message
    Conversation userMsg = new Conversation();
    userMsg.setSessionId(req.getSessionId());
    userMsg.setRole("USER");
    userMsg.setMessage(req.getMessage());
    conversationRepo.save(userMsg);

    // 2. Prepare messages for LLM
    List<Map<String, String>> messages = new ArrayList<>();

    messages.add(Map.of("role", "system", "content", getSystemPrompt()));

    List<Conversation> history = conversationRepo.findBySessionId(req.getSessionId());

    for (Conversation c : history) {
      messages.add(Map.of("role", "user", "content", req.getMessage()));
    }

    //  Call LLM
    String rawResponse = llmService.callLLM(messages);

    // Parse JSON (simple approach)
    Map<String, Object> parsed = parseJson(rawResponse);

    //  Update profile
    updateProfile(req.getSessionId(), parsed);

    // Get updated user profile
    UserProfile profile = profileRepo.findBySessionId(req.getSessionId());

    // 4. Decide next step
    boolean done = isProfileComplete(profile);

    String reply;
    if (!done) {
      reply = generateFollowUpQuestion(profile);
    } else {
      reply = "Great! Based on your profile, here are recommendations.";
    }
    // 5. Save AI message
    Conversation aiMsg = new Conversation();
    aiMsg.setSessionId(req.getSessionId());
    aiMsg.setRole("AI");
    aiMsg.setMessage(reply);
    conversationRepo.save(aiMsg);
    // 7. Generate recommendation if done
    List<CourseRecommendation> recommendations = null;
    if (done) {
      recommendations = recommendationService.recommend(profile);

      // 🔥 1. Delete old recommendations for this session
      recommendationRepo.deleteBySessionId(req.getSessionId());
      for (CourseRecommendation dto : recommendations) {
        Recommendation entity = new Recommendation();

        entity.setSessionId(req.getSessionId());
        entity.setCourseName(dto.getCourseName()); // map fields
        entity.setReason(dto.getReason());
        entity.setSelected(false);
        entity.setCourseId(dto.getCourseId());
        recommendationRepo.save(entity);
      }
    }

    return new ChatResponse(reply, done, recommendations);
  }

  private String getSystemPrompt() {
    return """
                Extract structured data from user input.

                Return ONLY valid JSON.
                Do NOT include explanations.
                Do NOT include markdown.
                Do NOT include backticks.

                Use this schema strictly:
                {
                "education": "",
                "domain": "",
                "experienceLevel": "",
                "intent": ""
                }
        """;
  }

  private Map<String, Object> parseJson(String json) {
    try {
      return new com.fasterxml.jackson.databind.ObjectMapper().readValue(json, Map.class);
    } catch (Exception e) {
      return Map.of("reply", json, "done", false);
    }
  }

  private void updateProfile(String sessionId, Map<String, Object> data) {

    UserProfile profile = profileRepo.findBySessionId(sessionId);
    if (profile == null) {
      profile = new UserProfile();
      profile.setSessionId(sessionId);
    }
    profile.setEducation((String) data.get("education"));
    if (data.get("domain") != null && data.get("domain") != "")
      profile.setDomain((String) data.get("domain"));
    if (data.get("experienceLevel") != null && data.get("experienceLevel") != "")
      profile.setExperienceLevel((String) data.get("experienceLevel"));
    if (data.get("intent") != null && data.get("intent") != "")
      profile.setCareerGoal((String) data.get("intent"));

    profileRepo.save(profile);
  }

  private boolean isProfileComplete(UserProfile profile) {

    return (!Objects.equals(profile.getCareerGoal(), "") && profile.getCareerGoal() != null)
        && (profile.getDomain() != null
            && !Objects.equals(profile.getDomain(), "")
            && (profile.getExperienceLevel() != null
                && !Objects.equals(profile.getExperienceLevel(), "")));
  }

  private String generateFollowUpQuestion(UserProfile profile) {

    if (Objects.equals(profile.getDomain(), "") || profile.getDomain() == null) {
      return "Which domain are you interested in? (Java, AI, Web Dev)";
    }

    if (Objects.equals(profile.getExperienceLevel(), "") || profile.getExperienceLevel() == null) {
      return "What is your experience level?";
    }

    if (Objects.equals(profile.getCareerGoal(), "") || profile.getCareerGoal() == null) {
      return "What is your goal? (job, learning, project)";
    }

    return "Tell me more about your learning goals.";
  }
}
