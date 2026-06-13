package com.lms.assessmentservice.service;



import com.lms.assessmentservice.entity.Assignment;
import com.lms.assessmentservice.entity.AssignmentSubmission;
import com.lms.assessmentservice.repository.AssignmentRepository;
import com.lms.assessmentservice.repository.AssignmentSubmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AssignmentService {

    @Autowired
    private AssignmentRepository assignmentRepository;

    @Autowired
    private AssignmentSubmissionRepository submissionRepository;

    // Create assignment
    public Assignment createAssignment(Assignment assignment) {
        return assignmentRepository.save(assignment);
    }

    // Get all assignments
    public List<Assignment> getAllAssignments() {
        return assignmentRepository.findAll();
    }

    // Get assignment by ID
    public Assignment getAssignmentById(Long id) {
        return assignmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));
    }

    // Get assignments by course
    public List<Assignment> getAssignmentsByCourse(Long courseId) {
        return assignmentRepository.findByCourseId(courseId);
    }

    // Update assignment
    public Assignment updateAssignment(Long id, Assignment assignmentDetails) {
        Assignment assignment = getAssignmentById(id);
        assignment.setTitle(assignmentDetails.getTitle());
        assignment.setDescription(assignmentDetails.getDescription());
        assignment.setMaxScore(assignmentDetails.getMaxScore());
        assignment.setDueDate(assignmentDetails.getDueDate());
        return assignmentRepository.save(assignment);
    }

    // Publish assignment
    public Assignment publishAssignment(Long id) {
        Assignment assignment = getAssignmentById(id);
        assignment.setPublished(true);
        return assignmentRepository.save(assignment);
    }

    // Delete assignment
    public void deleteAssignment(Long id) {
        assignmentRepository.deleteById(id);
    }

    // Submit assignment
    public AssignmentSubmission submitAssignment(Long assignmentId, Long learnerId, String submissionUrl, String comments) {
        if (submissionRepository.findByAssignmentIdAndLearnerId(assignmentId, learnerId).isPresent()) {
            throw new RuntimeException("Already submitted this assignment");
        }

        AssignmentSubmission submission = new AssignmentSubmission(assignmentId, learnerId, submissionUrl);
        submission.setComments(comments);
        return submissionRepository.save(submission);
    }

    // Get submissions by assignment
    public List<AssignmentSubmission> getSubmissionsByAssignment(Long assignmentId) {
        return submissionRepository.findByAssignmentId(assignmentId);
    }

    // Get submissions by learner
    public List<AssignmentSubmission> getSubmissionsByLearner(Long learnerId) {
        return submissionRepository.findByLearnerId(learnerId);
    }

    // Grade assignment submission
    public AssignmentSubmission gradeAssignmentSubmission(Long submissionId, Integer score, String feedback) {
        AssignmentSubmission submission = submissionRepository.findById(submissionId)
                .orElseThrow(() -> new RuntimeException("Submission not found"));
        submission.setScore(score);
        submission.setStatus("GRADED");
        submission.setFeedback(feedback);
        submission.setGradedAt(LocalDateTime.now());
        return submissionRepository.save(submission);
    }
}
