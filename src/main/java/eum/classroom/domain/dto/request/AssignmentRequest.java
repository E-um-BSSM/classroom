package eum.classroom.domain.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public record AssignmentRequest(
        String title,
        String description,
        @JsonProperty("due_date")
        String dueDate,
        Long difficulty
) {
}
