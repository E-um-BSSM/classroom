package eum.classroom.domain.assignment.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.classroom.domain.assignment.entity.Assignment;

public record AssignmentCreateResponse(
        @JsonProperty("assignment_id")
        Long assignmentId
) {
    public static AssignmentCreateResponse from(Assignment assignment) {
        return new AssignmentCreateResponse(assignment.getId());
    }
}
