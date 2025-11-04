package com.daniil.ormproject.service;

import com.daniil.ormproject.entity.*;
import com.daniil.ormproject.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuizService {

    private final QuizRepository quizRepository;
    private final QuizSubmissionRepository quizSubmissionRepository;
    private final QuestionRepository questionRepository;
    private final AnswerOptionRepository answerOptionRepository;

    public List<Question> getQuestions(Long quizId) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new IllegalArgumentException("Quiz not found"));
        return questionRepository.findByQuiz(quiz);
    }

    public QuizSubmission submitQuiz(User student, Long quizId, List<Long> selectedOptionIds) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new IllegalArgumentException("Quiz not found"));

        List<AnswerOption> selectedOptions = answerOptionRepository.findAllById(selectedOptionIds);
        long correctCount = selectedOptions.stream()
                .filter(AnswerOption::isCorrect)
                .count();

        int totalQuestions = questionRepository.findByQuiz(quiz).size();
        int score = (int) ((double) correctCount / totalQuestions * 100);

        QuizSubmission submission = QuizSubmission.builder()
                .quiz(quiz)
                .student(student)
                .score(score)
                .takenAt(LocalDateTime.now())
                .build();

        return quizSubmissionRepository.save(submission);
    }

    public List<QuizSubmission> findSubmissionsByStudent(User student) {
        return quizSubmissionRepository.findByStudent(student);
    }
}
