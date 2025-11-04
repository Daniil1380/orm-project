package com.daniil.ormproject.repository;

import com.daniil.ormproject.entity.Quiz;
import com.daniil.ormproject.entity.Module;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizRepository extends JpaRepository<Quiz, Long> {
    Quiz findByModule(Module module);
}
