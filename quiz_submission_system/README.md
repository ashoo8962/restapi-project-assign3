# Quiz Submission System - Spring Boot

Endpoints:
- POST /lessons/{lessonId}/quiz/submit
  - Body: { "userId":"<uuid>", "answers": { "q1":"A", "q2":"B" }, "passThreshold": 60.0 }
  - Rules: Users can submit quiz only once per lesson. Returns score and passed(boolean). Returns 409 if already submitted.

- GET /users/{userId}/lessons/{lessonId}/quiz-result
  - Returns stored score and pass/fail.

Run:
- Build: mvn package
- Run: mvn spring-boot:run
- H2 console: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:quizdb)

Notes:
- This is a starter project. For production: add auth, validation, DTOs, better error handling and tests.
