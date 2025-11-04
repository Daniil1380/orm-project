package com.daniil.ormproject.controller;

import com.daniil.ormproject.entity.QuizSubmission;
import com.daniil.ormproject.entity.User;
import com.daniil.ormproject.service.QuizService;
import com.daniil.ormproject.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quizzes")
@RequiredArgsConstructor
public class QuizController {

    private final QuizService quizService;
    private final UserService userService;

    @GetMapping("/{quizId}/questions")
    public ResponseEntity<?> getQuestions(@PathVariable Long quizId) {
        return ResponseEntity.ok(quizService.getQuestions(quizId));
    }

    @PostMapping("/{quizId}/submit")
    public ResponseEntity<QuizSubmission> submitQuiz(
            @PathVariable Long quizId,
            @RequestParam Long studentId,
            @RequestBody List<Long> selectedOptionIds
    ) {
        User student = userService.findById(studentId).orElse(null);
        if (student == null) return ResponseEntity.badRequest().build();

        return ResponseEntity.ok(quizService.submitQuiz(student, quizId, selectedOptionIds));
    }
}
