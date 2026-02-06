package eum.classroom.domain.assignment.application.dto.response;

import eum.classroom.domain.assignment.entity.SubmissionStatus;

import java.time.LocalDateTime;

public record AssignmentSearchResponse(
        Long assignmentId,
        String title,
        String description,
        LocalDateTime dueDate,
        LocalDateTime createdAt,
        SubmissionStatus status,
        Long difficulty
) {
}
