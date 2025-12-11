package com.example.quizsubmission.repository;

import com.example.quizsubmission.model.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface SubmissionRepository extends JpaRepository<Submission, UUID> {
    Optional<Submission> findByUserIdAndLessonId(UUID userId, UUID lessonId);
}
