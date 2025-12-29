package eum.classroom.domain.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record AssignmentResponse(
        @JsonProperty("assignment_id")
        Long assignmentId,
        String title,
        String description,
        @JsonProperty("due_date")
        String dueDate,
        Long difficulty,
        @JsonProperty("created_at")
        String createdAt
) {
}
