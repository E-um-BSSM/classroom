package eum.classroom.domain.member.application.dto.response;

import java.time.LocalDateTime;

public record MemberAcceptResponse(
        String userId,
        LocalDateTime joinedAt
) {
}
