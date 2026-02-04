package eum.classroom.domain.Assignment.application.dto.response;

import eum.classroom.domain.Assignment.entity.SubmissionStatus;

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
