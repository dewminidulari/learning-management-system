package com.lms.assessmentservice.service;

import com.lms.assessmentservice.entity.Submission;
import com.lms.assessmentservice.repository.SubmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SubmissionService {

    @Autowired
    private SubmissionRepository submissionRepository;

    // Submit quiz - NO JACKSON NEEDED
    public Submission submitQuiz(Long quizId, Long learnerId, String answersJson) {
        // Check if already submitted
        if (submissionRepository.findByQuizIdAndLearnerId(quizId, learnerId).isPresent()) {
            throw new RuntimeException("Already submitted this quiz");
        }

        Submission submission = new Submission(quizId, learnerId, answersJson);
        submission.setScore(0);  // Score will be set by instructor
        submission.setStatus("SUBMITTED");
        submission.setSubmittedAt(LocalDateTime.now());

        return submissionRepository.save(submission);
    }

    // Get submissions by learner
    public List<Submission> getSubmissionsByLearner(Long learnerId) {
        return submissionRepository.findByLearnerId(learnerId);
    }

    // Get submissions by quiz
    public List<Submission> getSubmissionsByQuiz(Long quizId) {
        return submissionRepository.findByQuizId(quizId);
    }

    // Get submission by ID
    public Submission getSubmissionById(Long id) {
        return submissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Submission not found"));
    }

    // Grade submission manually
    public Submission gradeSubmission(Long id, Integer score, String feedback) {
        Submission submission = getSubmissionById(id);
        submission.setScore(score);
        submission.setStatus("GRADED");
        submission.setFeedback(feedback);
        submission.setGradedAt(LocalDateTime.now());
        return submissionRepository.save(submission);
    }
}

