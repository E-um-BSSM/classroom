package eum.classroom.domain.member.application.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public record MemberRequest(
        @JsonProperty("user_id")
        String userId
) {
}
