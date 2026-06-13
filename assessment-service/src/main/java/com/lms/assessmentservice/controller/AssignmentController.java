package com.lms.assessmentservice.controller;


import com.lms.assessmentservice.entity.Assignment;
import com.lms.assessmentservice.entity.AssignmentSubmission;
import com.lms.assessmentservice.service.AssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/assessment/assignments")
public class AssignmentController {

    @Autowired
    private AssignmentService assignmentService;

    // Create assignment
    @PostMapping
    public ResponseEntity<Assignment> createAssignment(@RequestBody Assignment assignment) {
        return ResponseEntity.status(HttpStatus.CREATED).body(assignmentService.createAssignment(assignment));
    }

    // Get all assignments
    @GetMapping
    public ResponseEntity<List<Assignment>> getAllAssignments() {
        return ResponseEntity.ok(assignmentService.getAllAssignments());
    }

    // Get assignment by ID
    @GetMapping("/{id}")
    public ResponseEntity<Assignment> getAssignmentById(@PathVariable Long id) {
        return ResponseEntity.ok(assignmentService.getAssignmentById(id));
    }

    // Get assignments by course
    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<Assignment>> getAssignmentsByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(assignmentService.getAssignmentsByCourse(courseId));
    }

    // Update assignment
    @PutMapping("/{id}")
    public ResponseEntity<Assignment> updateAssignment(@PathVariable Long id, @RequestBody Assignment assignment) {
        return ResponseEntity.ok(assignmentService.updateAssignment(id, assignment));
    }

    // Publish assignment
    @PatchMapping("/{id}/publish")
    public ResponseEntity<Assignment> publishAssignment(@PathVariable Long id) {
        return ResponseEntity.ok(assignmentService.publishAssignment(id));
    }

    // Delete assignment
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAssignment(@PathVariable Long id) {
        assignmentService.deleteAssignment(id);
        return ResponseEntity.noContent().build();
    }

    // Submit assignment
    @PostMapping("/{assignmentId}/submit")
    public ResponseEntity<?> submitAssignment(@PathVariable Long assignmentId, @RequestBody Map<String, Object> request) {
        try {
            Long learnerId = Long.valueOf(request.get("learnerId").toString());
            String submissionUrl = request.get("submissionUrl").toString();
            String comments = request.get("comments") != null ? request.get("comments").toString() : null;

            AssignmentSubmission submission = assignmentService.submitAssignment(assignmentId, learnerId, submissionUrl, comments);
            return ResponseEntity.status(HttpStatus.CREATED).body(submission);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    // Get submissions by assignment
    @GetMapping("/{assignmentId}/submissions")
    public ResponseEntity<List<AssignmentSubmission>> getSubmissionsByAssignment(@PathVariable Long assignmentId) {
        return ResponseEntity.ok(assignmentService.getSubmissionsByAssignment(assignmentId));
    }

    // Grade assignment submission
    @PutMapping("/submissions/{submissionId}/grade")
    public ResponseEntity<AssignmentSubmission> gradeSubmission(@PathVariable Long submissionId, @RequestBody Map<String, Object> grade) {
        Integer score = (Integer) grade.get("score");
        String feedback = (String) grade.get("feedback");
        return ResponseEntity.ok(assignmentService.gradeAssignmentSubmission(submissionId, score, feedback));
    }
}
