package com.daniil.ormproject.repository;

import com.daniil.ormproject.entity.Submission;
import com.daniil.ormproject.entity.Assignment;
import com.daniil.ormproject.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubmissionRepository extends JpaRepository<Submission, Long> {
    Optional<Submission> findByAssignmentAndStudent(Assignment assignment, User student);
    List<Submission> findByStudent(User student);
}
