package com.lms.entollment_service.service;


import com.lms.entollment_service.entity.Enrollment;
import com.lms.entollment_service.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    public Enrollment enroll(Long courseId, Long learnerId) {

        if (enrollmentRepository.existsByCourseIdAndLearnerId(courseId, learnerId)) {
            throw new RuntimeException("Already enrolled in this course");
        }

        Enrollment enrollment = new Enrollment(courseId, learnerId);
        return enrollmentRepository.save(enrollment);
    }


    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }


    public Enrollment getEnrollmentById(Long id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));
    }


    public List<Enrollment> getEnrollmentsByLearner(Long learnerId) {
        return enrollmentRepository.findByLearnerId(learnerId);
    }


    public List<Enrollment> getEnrollmentsByCourse(Long courseId) {
        return enrollmentRepository.findByCourseId(courseId);
    }


    public Enrollment updateProgress(Long id, Integer progress) {
        Enrollment enrollment = getEnrollmentById(id);
        enrollment.setProgress(progress);


        if (progress >= 100) {
            enrollment.setStatus("COMPLETED");
            enrollment.setCompletedAt(LocalDateTime.now());
        }

        return enrollmentRepository.save(enrollment);
    }


    public Enrollment dropCourse(Long id) {
        Enrollment enrollment = getEnrollmentById(id);
        enrollment.setStatus("DROPPED");
        return enrollmentRepository.save(enrollment);
    }


    public List<Enrollment> getActiveEnrollmentsByLearner(Long learnerId) {
        return enrollmentRepository.findByLearnerIdAndStatus(learnerId, "ACTIVE");
    }


    public List<Enrollment> getCompletedEnrollmentsByLearner(Long learnerId) {
        return enrollmentRepository.findByLearnerIdAndStatus(learnerId, "COMPLETED");
    }


    public long getEnrollmentCountByCourse(Long courseId) {
        return enrollmentRepository.countByCourseId(courseId);
    }


    public long getActiveEnrollmentCountByCourse(Long courseId) {
        return enrollmentRepository.countByCourseIdAndStatus(courseId, "ACTIVE");
    }


    public boolean isEnrolled(Long courseId, Long learnerId) {
        return enrollmentRepository.existsByCourseIdAndLearnerId(courseId, learnerId);
    }


    public Enrollment getEnrollmentByCourseAndLearner(Long courseId, Long learnerId) {
        return enrollmentRepository.findByCourseIdAndLearnerId(courseId, learnerId)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));
    }
}