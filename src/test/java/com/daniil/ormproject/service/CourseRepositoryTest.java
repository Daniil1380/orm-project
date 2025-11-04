package com.daniil.ormproject.service;

import com.daniil.ormproject.entity.Category;
import com.daniil.ormproject.entity.Course;
import com.daniil.ormproject.entity.User;
import com.daniil.ormproject.repository.CategoryRepository;
import com.daniil.ormproject.repository.CourseRepository;
import com.daniil.ormproject.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class CourseRepositoryTest {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void testCreateCourse() {
        User teacher = new User();
        teacher.setName("Teacher");
        teacher.setEmail("teacher@example.com");
        teacher.setRole("TEACHER");
        userRepository.save(teacher);

        Category category = new Category();
        category.setName("Programming");
        categoryRepository.save(category);

        Course course = new Course();
        course.setTitle("Java Basics");
        course.setDescription("Learn Java from scratch");
        course.setStartDate(LocalDate.now());
        course.setDuration("10h");
        course.setTeacher(teacher);
        course.setCategory(category);

        Course saved = courseRepository.save(course);

        assertNotNull(saved.getId());
        assertEquals("Java Basics", saved.getTitle());
        assertEquals("Programming", saved.getCategory().getName());
        assertEquals("Teacher", saved.getTeacher().getName());
    }
}
