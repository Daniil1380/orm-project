package com.daniil.ormproject.repository;

import com.daniil.ormproject.entity.CourseReview;
import com.daniil.ormproject.entity.Course;
import com.daniil.ormproject.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseReviewRepository extends JpaRepository<CourseReview, Long> {
    List<CourseReview> findByCourse(Course course);
    List<CourseReview> findByStudent(User student);
}
