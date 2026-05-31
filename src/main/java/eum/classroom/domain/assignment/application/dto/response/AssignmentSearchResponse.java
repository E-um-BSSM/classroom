package eum.classroom.domain.assignment.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.classroom.domain.assignment.entity.Assignment;
import eum.classroom.domain.assignment.entity.SubmissionStatus;

import java.time.LocalDateTime;

public record AssignmentSearchResponse(
        @JsonProperty("assignment_id")
        Long assignmentId,

        String title,

        String description,

        @JsonProperty("due_date")
        LocalDateTime dueDate,

        @JsonProperty("created_at")
        LocalDateTime createdAt,

        SubmissionStatus status,

        Long difficulty
) {
    public static AssignmentSearchResponse from(SubmissionStatus status, Assignment assignment) {
        return new AssignmentSearchResponse(
                assignment.getId(),
                assignment.getTitle(),
                assignment.getDescription(),
                assignment.getDueDate(),
                assignment.getCreatedAt(),
                status,
                assignment.getDifficulty()
        );
    }
}
