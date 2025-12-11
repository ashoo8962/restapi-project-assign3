package com.example.quizsubmission.controller;

import com.example.quizsubmission.model.Submission;
import com.example.quizsubmission.repository.UserRepository;
import com.example.quizsubmission.repository.LessonRepository;
import com.example.quizsubmission.service.QuizService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
public class QuizController {
    private final QuizService quizService;
    private final UserRepository userRepository;
    private final LessonRepository lessonRepository;

    public QuizController(QuizService quizService, UserRepository userRepository, LessonRepository lessonRepository){
        this.quizService = quizService;
        this.userRepository = userRepository;
        this.lessonRepository = lessonRepository;
    }

    /**
     * Submit quiz answers for a lesson.
     * Body: { "userId": "<uuid>", "answers": { "q1":"A", "q2":"B" }, "passThreshold": 60.0 }
     */
    @PostMapping("/lessons/{lessonId}/quiz/submit")
    public ResponseEntity<?> submitQuiz(@PathVariable String lessonId, @RequestBody Map<String,Object> body){
        try {
            UUID userId = UUID.fromString((String)body.get("userId"));
            Map<String,String> answers = (Map<String,String>) body.get("answers");
            double passThreshold = body.get("passThreshold") != null ? ((Number)body.get("passThreshold")).doubleValue() : 60.0;

            var s = quizService.submitQuiz(userId, UUID.fromString(lessonId), answers, passThreshold);
            Map<String,Object> resp = new HashMap<>();
            resp.put("score", s.getScore());
            resp.put("passed", s.getPassed());
            resp.put("submissionId", s.getId());
            return ResponseEntity.status(201).body(resp);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        } catch (IllegalStateException ex) {
            return ResponseEntity.status(409).body(Map.of("error", ex.getMessage()));
        } catch (Exception ex) {
            return ResponseEntity.status(500).body(Map.of("error", ex.getMessage()));
        }
    }

    /**
     * Get quiz result for a user & lesson
     */
    @GetMapping("/users/{userId}/lessons/{lessonId}/quiz-result")
    public ResponseEntity<?> getResult(@PathVariable String userId, @PathVariable String lessonId) {
        try {
            var opt = quizService.getResult(UUID.fromString(userId), UUID.fromString(lessonId));
            if (opt.isEmpty()) return ResponseEntity.status(404).body(Map.of("error", "submission not found"));
            Submission s = opt.get();
            Map<String,Object> resp = new HashMap<>();
            resp.put("submissionId", s.getId());
            resp.put("score", s.getScore());
            resp.put("passed", s.getPassed());
            resp.put("submittedAt", s.getSubmittedAt());
            return ResponseEntity.ok(resp);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        }
    }
}
