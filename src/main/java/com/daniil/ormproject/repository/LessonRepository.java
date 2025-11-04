package com.daniil.ormproject.repository;

import com.daniil.ormproject.entity.Lesson;
import com.daniil.ormproject.entity.Module;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LessonRepository extends JpaRepository<Lesson, Long> {
    List<Lesson> findByModule(Module module);
}
