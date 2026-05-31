package eum.classroom.domain.assignment.application.dto.request;

import jakarta.validation.constraints.NotNull;

public record SubmissionFeedbackRequest(
        String feedback,

        @NotNull
        Long score
) {
}
