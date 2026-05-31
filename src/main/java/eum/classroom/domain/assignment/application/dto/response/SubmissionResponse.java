package eum.classroom.domain.assignment.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.classroom.domain.assignment.entity.Submission;

import java.time.LocalDateTime;

public record SubmissionResponse(
        @JsonProperty("submission_id") Long submissionId,
        @JsonProperty("user_id") String userId,
        String content,
        @JsonProperty("file_url") String fileUrl,
        @JsonProperty("submitted_at") LocalDateTime submittedAt,
        @JsonProperty("graded_at") LocalDateTime gradedAt,
        Integer score,
        String feedback,
        String status
) {
    public static SubmissionResponse from(Submission s) {
        return new SubmissionResponse(
                s.getId(), s.getUserId(), s.getContent(), s.getFileUrl(),
                s.getSubmittedAt(), s.getGradedAt(), s.getScore(),
                s.getFeedback(), s.getStatus().name()
        );
    }
}
