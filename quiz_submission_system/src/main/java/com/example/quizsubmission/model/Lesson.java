package com.example.quizsubmission.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "lessons")
public class Lesson {
    @Id
    @GeneratedValue
    private UUID id;
    private String title;

    // store correct answers as a JSON string (simple approach for starter)
    @Column(columnDefinition = "TEXT")
    private String correctAnswersJson;

    public Lesson(){}
    // getters/setters
    public java.util.UUID getId(){return id;}
    public void setId(java.util.UUID id){this.id=id;}
    public String getTitle(){return title;}
    public void setTitle(String title){this.title=title;}
    public String getCorrectAnswersJson(){return correctAnswersJson;}
    public void setCorrectAnswersJson(String correctAnswersJson){this.correctAnswersJson=correctAnswersJson;}
}
