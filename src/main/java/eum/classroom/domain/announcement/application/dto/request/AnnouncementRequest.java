package eum.classroom.domain.announcement.application.dto.request;

import jakarta.validation.constraints.NotBlank;

public record AnnouncementRequest(
        @NotBlank String title,
        @NotBlank String content
) {
}
