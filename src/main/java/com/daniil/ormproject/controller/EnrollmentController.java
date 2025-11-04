package com.daniil.ormproject.controller;

import com.daniil.ormproject.entity.Course;
import com.daniil.ormproject.entity.Enrollment;
import com.daniil.ormproject.entity.User;
import com.daniil.ormproject.service.CourseService;
import com.daniil.ormproject.service.EnrollmentService;
import com.daniil.ormproject.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;
    private final UserService userService;
    private final CourseService courseService;

    @PostMapping
    public ResponseEntity<Enrollment> enroll(@RequestParam Long userId, @RequestParam Long courseId) {
        User student = userService.findById(userId).orElse(null);
        Course course = courseService.findById(courseId).orElse(null);

        if (student == null || course == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(enrollmentService.enrollStudent(student, course));
    }

    @GetMapping("/student/{id}")
    public List<Enrollment> getStudentEnrollments(@PathVariable Long id) {
        User student = userService.findById(id).orElseThrow();
        return enrollmentService.findByStudent(student);
    }

    @GetMapping("/course/{id}")
    public List<Enrollment> getCourseEnrollments(@PathVariable Long id) {
        Course course = courseService.findById(id).orElseThrow();
        return enrollmentService.findByCourse(course);
    }
}
