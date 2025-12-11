package com.example.quizsubmission.repository;

import com.example.quizsubmission.model.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface LessonRepository extends JpaRepository<Lesson, UUID> {
}
