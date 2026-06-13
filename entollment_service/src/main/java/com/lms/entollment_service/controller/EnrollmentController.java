package com.lms.entollment_service.controller;


import com.lms.entollment_service.entity.Enrollment;
import com.lms.entollment_service.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;


    @PostMapping
    public ResponseEntity<?> enroll(@RequestBody Map<String, Long> request) {
        try {
            Long courseId = request.get("courseId");
            Long learnerId = request.get("learnerId");
            Enrollment enrollment = enrollmentService.enroll(courseId, learnerId);
            return ResponseEntity.status(HttpStatus.CREATED).body(enrollment);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }


    @GetMapping
    public ResponseEntity<List<Enrollment>> getAllEnrollments() {
        return ResponseEntity.ok(enrollmentService.getAllEnrollments());
    }


    @GetMapping("/{id}")
    public ResponseEntity<Enrollment> getEnrollmentById(@PathVariable Long id) {
        return ResponseEntity.ok(enrollmentService.getEnrollmentById(id));
    }


    @GetMapping("/learner/{learnerId}")
    public ResponseEntity<List<Enrollment>> getEnrollmentsByLearner(@PathVariable Long learnerId) {
        return ResponseEntity.ok(enrollmentService.getEnrollmentsByLearner(learnerId));
    }


    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<Enrollment>> getEnrollmentsByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(enrollmentService.getEnrollmentsByCourse(courseId));
    }


    @PutMapping("/{id}/progress")
    public ResponseEntity<Enrollment> updateProgress(@PathVariable Long id, @RequestBody Map<String, Integer> request) {
        Integer progress = request.get("progress");
        return ResponseEntity.ok(enrollmentService.updateProgress(id, progress));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Enrollment> dropCourse(@PathVariable Long id) {
        return ResponseEntity.ok(enrollmentService.dropCourse(id));
    }


    @GetMapping("/learner/{learnerId}/active")
    public ResponseEntity<List<Enrollment>> getActiveEnrollments(@PathVariable Long learnerId) {
        return ResponseEntity.ok(enrollmentService.getActiveEnrollmentsByLearner(learnerId));
    }


    @GetMapping("/learner/{learnerId}/completed")
    public ResponseEntity<List<Enrollment>> getCompletedEnrollments(@PathVariable Long learnerId) {
        return ResponseEntity.ok(enrollmentService.getCompletedEnrollmentsByLearner(learnerId));
    }


    @GetMapping("/course/{courseId}/count")
    public ResponseEntity<Map<String, Long>> getEnrollmentCount(@PathVariable Long courseId) {
        Map<String, Long> response = new HashMap<>();
        response.put("count", enrollmentService.getEnrollmentCountByCourse(courseId));
        return ResponseEntity.ok(response);
    }


    @GetMapping("/check")
    public ResponseEntity<Map<String, Boolean>> checkEnrollment(@RequestParam Long courseId, @RequestParam Long learnerId) {
        Map<String, Boolean> response = new HashMap<>();
        response.put("enrolled", enrollmentService.isEnrolled(courseId, learnerId));
        return ResponseEntity.ok(response);
    }
}
