package com.daniil.ormproject.repository;

import com.daniil.ormproject.entity.Course;
import com.daniil.ormproject.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByTeacher(User teacher);
    List<Course> findByCategoryName(String categoryName);
}
