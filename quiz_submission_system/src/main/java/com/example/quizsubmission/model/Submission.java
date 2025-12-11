package com.example.quizsubmission.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "submissions", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "lesson_id"}))
public class Submission {
    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    private User user;

    @ManyToOne
    private Lesson lesson;

    @Column(columnDefinition = "TEXT")
    private String answersJson; // user answers as JSON string

    private Double score;
    private Boolean passed;
    private Instant submittedAt = Instant.now();

    public Submission(){}

    // getters/setters
    public UUID getId(){return id;}
    public void setId(UUID id){this.id=id;}
    public User getUser(){return user;}
    public void setUser(User user){this.user=user;}
    public Lesson getLesson(){return lesson;}
    public void setLesson(Lesson lesson){this.lesson=lesson;}
    public String getAnswersJson(){return answersJson;}
    public void setAnswersJson(String answersJson){this.answersJson=answersJson;}
    public Double getScore(){return score;}
    public void setScore(Double score){this.score=score;}
    public Boolean getPassed(){return passed;}
    public void setPassed(Boolean passed){this.passed=passed;}
    public Instant getSubmittedAt(){return submittedAt;}
    public void setSubmittedAt(Instant submittedAt){this.submittedAt=submittedAt;}
}
