package com.daniil.ormproject.controller;

import com.daniil.ormproject.entity.Assignment;
import com.daniil.ormproject.entity.Lesson;
import com.daniil.ormproject.service.AssignmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;

    @GetMapping("/lesson/{lessonId}")
    public List<Assignment> getByLesson(@PathVariable Lesson lessonId) {
        return assignmentService.findByLesson(lessonId);
    }

    @PostMapping
    public Assignment create(@RequestBody Assignment assignment) {
        return assignmentService.save(assignment);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        assignmentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
