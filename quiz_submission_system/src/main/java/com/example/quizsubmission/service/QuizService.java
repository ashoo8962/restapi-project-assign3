package com.example.quizsubmission.service;

import com.example.quizsubmission.model.*;
import com.example.quizsubmission.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class QuizService {
    private final SubmissionRepository submissionRepository;
    private final UserRepository userRepository;
    private final LessonRepository lessonRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public QuizService(SubmissionRepository submissionRepository, UserRepository userRepository, LessonRepository lessonRepository) {
        this.submissionRepository = submissionRepository;
        this.userRepository = userRepository;
        this.lessonRepository = lessonRepository;
    }

    @Transactional
    public Submission submitQuiz(UUID userId, UUID lessonId, Map<String,String> answers, double passThresholdPercent) throws Exception {
        // check user and lesson
        var user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("user not found"));
        var lesson = lessonRepository.findById(lessonId).orElseThrow(() -> new IllegalArgumentException("lesson not found"));

        // check if already submitted
        var existing = submissionRepository.findByUserIdAndLessonId(userId, lessonId);
        if (existing.isPresent()) {
            throw new IllegalStateException("quiz already submitted for this lesson by user");
        }

        // load correct answers from lesson.correctAnswersJson (assumed JSON object: { "q1":"A", "q2":"C", ... })
        Map<String,String> correct = new HashMap<>();
        if (lesson.getCorrectAnswersJson() != null && !lesson.getCorrectAnswersJson().isBlank()) {
            correct = objectMapper.readValue(lesson.getCorrectAnswersJson(), HashMap.class);
        }

        int total = correct.size();
        int correctCount = 0;
        for (var entry : correct.entrySet()) {
            String qid = entry.getKey();
            String correctOpt = entry.getValue();
            String userOpt = answers.get(qid);
            if (userOpt != null && userOpt.equalsIgnoreCase(correctOpt)) correctCount++;
        }

        double scorePercent = total == 0 ? 0.0 : (100.0 * correctCount / total);
        boolean passed = scorePercent >= passThresholdPercent;

        Submission s = new Submission();
        s.setUser(user);
        s.setLesson(lesson);
        s.setAnswersJson(objectMapper.writeValueAsString(answers));
        s.setScore(scorePercent);
        s.setPassed(passed);
        return submissionRepository.save(s);
    }

    public Optional<Submission> getResult(UUID userId, UUID lessonId) {
        return submissionRepository.findByUserIdAndLessonId(userId, lessonId);
    }
}
