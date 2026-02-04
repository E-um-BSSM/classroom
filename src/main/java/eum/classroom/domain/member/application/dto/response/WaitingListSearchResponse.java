package eum.classroom.domain.member.application.dto.response;

import java.time.LocalDateTime;

public record WaitingListSearchResponse(
        String userId,
        LocalDateTime addedAt
) {
}
