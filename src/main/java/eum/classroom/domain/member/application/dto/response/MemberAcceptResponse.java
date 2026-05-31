package eum.classroom.domain.member.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.classroom.domain.member.entity.ClassroomMember;

import java.time.LocalDateTime;

public record MemberAcceptResponse(
        @JsonProperty("joined_at")
        LocalDateTime joinedAt
) {
        public static MemberAcceptResponse from(ClassroomMember member) {
                return new MemberAcceptResponse(member.getJoinedAt());
        }
}
