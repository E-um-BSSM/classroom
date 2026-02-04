package eum.classroom.domain.assignment.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.classroom.domain.assignment.entity.Submission;

public record SubmissionSubmitResponse(
        @JsonProperty("submission_id")
        Long submissionId
) {
    public static SubmissionSubmitResponse from(Submission submission) {
        return new SubmissionSubmitResponse(submission.getId());
    }
}
