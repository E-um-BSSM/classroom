package eum.classroom.domain.assignment.application.dto.request;
import com.fasterxml.jackson.annotation.JsonProperty;
import eum.classroom.domain.assignment.entity.Assignment;

import java.time.LocalDateTime;

public record AssignmentCreateRequest(
        String title,

        String description,

        @JsonProperty("due_date")
        LocalDateTime dueDate,

        Long difficulty
) {
    public Assignment toEntity(Long classroomId) {
        return Assignment.builder()
                .classroomId(classroomId)
                .title(this.title)
                .description(this.description)
                .dueDate(this.dueDate)
                .difficulty(this.difficulty)
                .build();
    }
}
