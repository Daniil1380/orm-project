package com.daniil.ormproject.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class QuizSubmissionDto {

    @NotNull(message = "Quiz ID is required")
    private Long quizId;

    @NotNull(message = "Student ID is required")
    private Long studentId;

    @NotEmpty(message = "Selected options cannot be empty")
    private List<Long> selectedOptionIds;
}
