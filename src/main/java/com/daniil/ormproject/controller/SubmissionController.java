package com.daniil.ormproject.controller;

import com.daniil.ormproject.entity.Assignment;
import com.daniil.ormproject.entity.Submission;
import com.daniil.ormproject.entity.User;
import com.daniil.ormproject.service.AssignmentService;
import com.daniil.ormproject.service.SubmissionService;
import com.daniil.ormproject.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
public class SubmissionController {

    private final SubmissionService submissionService;
    private final AssignmentService assignmentService;
    private final UserService userService;

    @PostMapping
    public ResponseEntity<Submission> submit(
            @RequestParam Long studentId,
            @RequestParam Long assignmentId,
            @RequestBody String content
    ) {
        User student = userService.findById(studentId).orElse(null);
        Assignment assignment = assignmentService.findById(assignmentId).orElse(null);

        if (student == null || assignment == null) {
            return ResponseEntity.badRequest().build();
        }

        Submission submission = submissionService.submitAssignment(assignment, student, content);
        return ResponseEntity.ok(submission);
    }

    @GetMapping("/student/{id}")
    public List<Submission> getByStudent(@PathVariable Long id) {
        User student = userService.findById(id).orElseThrow();
        return submissionService.findByStudent(student);
    }
}
