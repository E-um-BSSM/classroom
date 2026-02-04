package eum.classroom.domain.Assignment.application.dto.request;

import java.time.LocalDateTime;

public record AssignmentCreateRequest(
        String title,
        String description,
        LocalDateTime dueDate,
        Long difficulty
) {
}
