package eum.classroom.domain.classroom.application.dto.response;

import java.time.LocalDateTime;

public record WaitingListSearchResponse(
        String userId,
        LocalDateTime joinedAt
) {
}
