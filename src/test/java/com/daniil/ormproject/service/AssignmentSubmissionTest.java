package com.daniil.ormproject.service;

import com.daniil.ormproject.entity.Assignment;
import com.daniil.ormproject.entity.Lesson;
import com.daniil.ormproject.entity.Submission;
import com.daniil.ormproject.entity.User;
import com.daniil.ormproject.repository.AssignmentRepository;
import com.daniil.ormproject.repository.LessonRepository;
import com.daniil.ormproject.repository.SubmissionRepository;
import com.daniil.ormproject.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Profile;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class AssignmentSubmissionTest {

    @Autowired
    private AssignmentRepository assignmentRepository;

    @Autowired
    private SubmissionRepository submissionRepository;

    @Autowired
    private LessonRepository lessonRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    void testSubmitAssignment() {
        User student = new User();
        student.setName("Student A");
        student.setEmail("studentA@example.com");
        student.setRole("STUDENT");
        userRepository.save(student);

        Lesson lesson = new Lesson();
        lesson.setTitle("Intro Lesson");
        lessonRepository.save(lesson);

        Assignment assignment = new Assignment();
        assignment.setTitle("Homework 1");
        assignment.setDescription("Complete exercises");
        assignment.setLesson(lesson);
        assignment.setMaxScore(100);
        assignmentRepository.save(assignment);

        Submission submission = new Submission();
        submission.setAssignment(assignment);
        submission.setStudent(student);
        submission.setSubmittedAt(LocalDateTime.now());
        submission.setContent("My solution");
        submission.setScore(95);
        submission.setFeedback("Good work");

        Submission saved = submissionRepository.save(submission);

        assertNotNull(saved.getId());
        assertEquals("Homework 1", saved.getAssignment().getTitle());
        assertEquals("Student A", saved.getStudent().getName());
        assertEquals(95, saved.getScore());
    }
}
