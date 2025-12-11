package com.example.quizsubmission.config;

import com.example.quizsubmission.model.*;
import com.example.quizsubmission.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Map;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner init(UserRepository ur, LessonRepository lr) {
        return args -> {
            User u1 = new User();
            u1.setName("Alice");
            u1.setEmail("alice@example.com");
            ur.save(u1);

            User u2 = new User();
            u2.setName("Bob");
            u2.setEmail("bob@example.com");
            ur.save(u2);

            Lesson l1 = new Lesson();
            l1.setTitle("Intro to Java");
            // sample correct answers
            ObjectMapper om = new ObjectMapper();
            Map<String,String> correct = Map.of("q1","A","q2","B","q3","C");
            l1.setCorrectAnswersJson(om.writeValueAsString(correct));
            lr.save(l1);

            Lesson l2 = new Lesson();
            l2.setTitle("Data Structures");
            Map<String,String> correct2 = Map.of("q1","B","q2","C");
            l2.setCorrectAnswersJson(om.writeValueAsString(correct2));
            lr.save(l2);
        };
    }
}
