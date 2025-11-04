package com.daniil.ormproject.repository;

import com.daniil.ormproject.entity.Module;
import com.daniil.ormproject.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ModuleRepository extends JpaRepository<Module, Long> {
    List<Module> findByCourse(Course course);
}
