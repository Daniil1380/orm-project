package com.daniil.ormproject.service;

import com.daniil.ormproject.entity.Module;
import com.daniil.ormproject.entity.Quiz;
import com.daniil.ormproject.entity.QuizSubmission;
import com.daniil.ormproject.entity.User;
import com.daniil.ormproject.repository.ModuleRepository;
import com.daniil.ormproject.repository.QuizRepository;
import com.daniil.ormproject.repository.QuizSubmissionRepository;
import com.daniil.ormproject.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class QuizSubmissionTest {

    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private QuizSubmissionRepository quizSubmissionRepository;

    @Autowired
    private ModuleRepository moduleRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    void testSubmitQuiz() {
        User student = new User();
        student.setName("Quiz Student");
        student.setEmail("quizstudent@example.com");
        student.setRole("STUDENT");
        userRepository.save(student);

        Module module = new Module();
        module.setTitle("Module 1");
        moduleRepository.save(module);

        Quiz quiz = new Quiz();
        quiz.setTitle("Java Basics Quiz");
        quiz.setTimeLimit(30); // минут
        quiz.setModule(module);
        quizRepository.save(quiz);

        QuizSubmission submission = new QuizSubmission();
        submission.setQuiz(quiz);
        submission.setStudent(student);
        submission.setScore(85);
        submission.setTakenAt(LocalDateTime.now());

        QuizSubmission saved = quizSubmissionRepository.save(submission);

        assertNotNull(saved.getId());
        assertEquals("Java Basics Quiz", saved.getQuiz().getTitle());
        assertEquals("Quiz Student", saved.getStudent().getName());
        assertEquals(85, saved.getScore());
    }
}
