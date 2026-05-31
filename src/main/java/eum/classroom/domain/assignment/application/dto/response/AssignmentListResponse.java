package eum.classroom.domain.assignment.application.dto.response;

import java.util.List;

public record AssignmentListResponse(
        List<AssignmentSearchResponse> assignments
) {
    public static AssignmentListResponse of(List<AssignmentSearchResponse> responses) {
        return new AssignmentListResponse(responses);
    }
}
