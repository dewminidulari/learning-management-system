package com.lms.entollment_service.repository;

import com.lms.entollment_service.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    List<Enrollment> findByLearnerId(Long learnerId);

    List<Enrollment> findByCourseId(Long courseId);

    List<Enrollment> findByLearnerIdAndStatus(Long learnerId, String status);

    List<Enrollment> findByCourseIdAndStatus(Long courseId, String status);

    Optional<Enrollment> findByCourseIdAndLearnerId(Long courseId, Long learnerId);

    boolean existsByCourseIdAndLearnerId(Long courseId, Long learnerId);

    long countByCourseId(Long courseId);

    long countByCourseIdAndStatus(Long courseId, String status);
}