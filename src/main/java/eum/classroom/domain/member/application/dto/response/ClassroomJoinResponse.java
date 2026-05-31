package eum.classroom.domain.member.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.classroom.domain.member.entity.WaitingList;

import java.time.LocalDateTime;

public record ClassroomJoinResponse(
        @JsonProperty("added_at")
        LocalDateTime addedAt
) {
    public static ClassroomJoinResponse from(WaitingList waitingList) {
        return new ClassroomJoinResponse(waitingList.getAddedAt());
    }
}
