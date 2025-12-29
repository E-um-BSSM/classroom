package eum.classroom.domain.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record AssignmentSearchResponse(
        @JsonProperty("assignment_id")
        Long assignmentId,
        String title,
        String description,
        @JsonProperty("due_date")
        String dueDate,
        @JsonProperty("created_at")
        String createdAt,
        String status,
        Boolean graded
) {
}
