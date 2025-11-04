package com.daniil.ormproject.service;

import com.daniil.ormproject.entity.Course;
import com.daniil.ormproject.entity.Enrollment;
import com.daniil.ormproject.entity.User;
import com.daniil.ormproject.repository.EnrollmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;

    public Enrollment enrollStudent(User student, Course course) {
        Optional<Enrollment> existing = enrollmentRepository.findByStudentAndCourse(student, course);
        if (existing.isPresent()) {
            return existing.get();
        }
        Enrollment enrollment = Enrollment.builder()
                .student(student)
                .course(course)
                .build();
        return enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> findByStudent(User student) {
        return enrollmentRepository.findByStudent(student);
    }

    public List<Enrollment> findByCourse(Course course) {
        return enrollmentRepository.findByCourse(course);
    }

    public void delete(Long id) {
        enrollmentRepository.deleteById(id);
    }
}
