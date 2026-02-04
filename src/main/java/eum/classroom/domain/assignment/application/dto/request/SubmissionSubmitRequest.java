package eum.classroom.domain.assignment.application.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.classroom.domain.assignment.entity.Submission;
import jakarta.validation.constraints.NotNull;

public record SubmissionSubmitRequest(
        @NotNull
        String content,

        @NotNull
        @JsonProperty("file_url")
        String fileUrl
) {
    public Submission toEntity(Long assignmentId, String userId) {
        return Submission.builder()
                .content(this.content)
                .fileUrl(this.fileUrl)
                .assignmentId(assignmentId)
                .userId(userId)
                .build();
    }
}
