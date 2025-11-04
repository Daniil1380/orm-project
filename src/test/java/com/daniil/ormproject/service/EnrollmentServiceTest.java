package com.daniil.ormproject.service;

import com.daniil.ormproject.entity.Course;
import com.daniil.ormproject.entity.Enrollment;
import com.daniil.ormproject.entity.User;
import com.daniil.ormproject.repository.CourseRepository;
import com.daniil.ormproject.repository.EnrollmentRepository;
import com.daniil.ormproject.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class EnrollmentServiceTest {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Test
    void testEnrollStudent() {
        User student = new User();
        student.setName("Student One");
        student.setEmail("student1@example.com");
        student.setRole("STUDENT");
        userRepository.save(student);

        Course course = new Course();
        course.setTitle("Spring Boot");
        course.setStartDate(LocalDate.now());
        course.setDuration("8h");
        courseRepository.save(course);

        Enrollment enrollment = new Enrollment();
        enrollment.setCourse(course);
        enrollment.setEnrollDate(LocalDate.now());
        enrollment.setStatus("ACTIVE");

        Enrollment saved = enrollmentRepository.save(enrollment);

        assertNotNull(saved.getId());
        assertEquals("Spring Boot", saved.getCourse().getTitle());
    }
}
