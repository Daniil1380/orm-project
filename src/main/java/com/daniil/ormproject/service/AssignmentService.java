package com.daniil.ormproject.service;

import com.daniil.ormproject.entity.Assignment;
import com.daniil.ormproject.entity.Lesson;
import com.daniil.ormproject.repository.AssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;

    public List<Assignment> findByLesson(Lesson lesson) {
        return assignmentRepository.findByLesson(lesson);
    }

    public Optional<Assignment> findById(Long id) {
        return assignmentRepository.findById(id);
    }

    public Assignment save(Assignment assignment) {
        return assignmentRepository.save(assignment);
    }

    public void delete(Long id) {
        assignmentRepository.deleteById(id);
    }
}
