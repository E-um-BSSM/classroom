package eum.classroom.domain.member.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.classroom.domain.member.entity.WaitingList;

import java.time.LocalDateTime;

public record WaitingSearchResponse(
        @JsonProperty("user_id")
        String userId,

        @JsonProperty("added_at")
        LocalDateTime addedAt
) {
    public static WaitingSearchResponse from(WaitingList waitingList) {
        return new WaitingSearchResponse(
                waitingList.getId().getUserId(),
                waitingList.getAddedAt()
        );
    }
}
