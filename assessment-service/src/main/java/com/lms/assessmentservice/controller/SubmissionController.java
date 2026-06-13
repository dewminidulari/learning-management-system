package com.lms.assessmentservice.controller;


import com.lms.assessmentservice.entity.Submission;
import com.lms.assessmentservice.service.SubmissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/assessment/submissions")
public class SubmissionController {

    @Autowired
    private SubmissionService submissionService;

    // Submit quiz
    @PostMapping
    public ResponseEntity<?> submitQuiz(@RequestBody Map<String, Object> request) {
        try {
            Long quizId = Long.valueOf(request.get("quizId").toString());
            Long learnerId = Long.valueOf(request.get("learnerId").toString());
            String answers = request.get("answers").toString();

            Submission submission = submissionService.submitQuiz(quizId, learnerId, answers);
            return ResponseEntity.status(HttpStatus.CREATED).body(submission);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    // Get submissions by learner
    @GetMapping("/learner/{learnerId}")
    public ResponseEntity<List<Submission>> getSubmissionsByLearner(@PathVariable Long learnerId) {
        return ResponseEntity.ok(submissionService.getSubmissionsByLearner(learnerId));
    }

    // Get submissions by quiz
    @GetMapping("/quiz/{quizId}")
    public ResponseEntity<List<Submission>> getSubmissionsByQuiz(@PathVariable Long quizId) {
        return ResponseEntity.ok(submissionService.getSubmissionsByQuiz(quizId));
    }

    // Get submission by ID
    @GetMapping("/{id}")
    public ResponseEntity<Submission> getSubmissionById(@PathVariable Long id) {
        return ResponseEntity.ok(submissionService.getSubmissionById(id));
    }

    // Grade submission
    @PutMapping("/{id}/grade")
    public ResponseEntity<Submission> gradeSubmission(@PathVariable Long id, @RequestBody Map<String, Object> grade) {
        Integer score = (Integer) grade.get("score");
        String feedback = (String) grade.get("feedback");
        return ResponseEntity.ok(submissionService.gradeSubmission(id, score, feedback));
    }
}
