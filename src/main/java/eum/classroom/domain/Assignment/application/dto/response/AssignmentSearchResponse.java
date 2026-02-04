package eum.classroom.domain.submission.application.dto.response;

import eum.classroom.domain.submission.entity.SubmissionStatus;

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
