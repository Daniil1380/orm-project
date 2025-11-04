package com.daniil.ormproject.service;

import com.daniil.ormproject.entity.Assignment;
import com.daniil.ormproject.entity.Submission;
import com.daniil.ormproject.entity.User;
import com.daniil.ormproject.repository.SubmissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SubmissionService {

    private final SubmissionRepository submissionRepository;

    public Submission submitAssignment(Assignment assignment, User student, String content) {
        Optional<Submission> existing = submissionRepository.findByAssignmentAndStudent(assignment, student);
        if (existing.isPresent()) {
            Submission submission = existing.get();
            submission.setContent(content);
            submission.setSubmittedAt(LocalDateTime.now());
            return submissionRepository.save(submission);
        }
        Submission newSubmission = Submission.builder()
                .assignment(assignment)
                .student(student)
                .content(content)
                .submittedAt(LocalDateTime.now())
                .build();
        return submissionRepository.save(newSubmission);
    }

    public List<Submission> findByStudent(User student) {
        return submissionRepository.findByStudent(student);
    }
}
