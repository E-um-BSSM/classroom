package eum.classroom.domain.assignment.application.repository;

import eum.classroom.domain.assignment.entity.Submission;
import eum.classroom.domain.assignment.entity.SubmissionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SubmissionRepository extends JpaRepository<Submission, Long> {
    Boolean existsByAssignmentIdAndUserId(Long assignmentId, String userId);

    Optional<Submission> findByAssignmentIdAndUserId(Long assignmentId, String userId);

    java.util.List<Submission> findByAssignmentId(Long assignmentId);
}
