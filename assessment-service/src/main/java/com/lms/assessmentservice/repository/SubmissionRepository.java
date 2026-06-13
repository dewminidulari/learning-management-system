package com.lms.assessmentservice.repository;


import com.lms.assessmentservice.entity.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface SubmissionRepository extends JpaRepository<Submission, Long> {
    List<Submission> findByLearnerId(Long learnerId);
    List<Submission> findByQuizId(Long quizId);
    Optional<Submission> findByQuizIdAndLearnerId(Long quizId, Long learnerId);
}