package eum.classroom.domain.assignment.application.repository;

import eum.classroom.domain.assignment.entity.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubmissionRepository extends JpaRepository<Submission, Long> {
    Boolean existsByAssignmentIdAndUserId(Long assignmentId, String userId);
}
