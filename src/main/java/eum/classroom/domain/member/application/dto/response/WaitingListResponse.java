package eum.classroom.domain.member.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record WaitingListResponse(
        @JsonProperty("waiting_list")
        List<WaitingSearchResponse> waitingList
) {
    public static WaitingListResponse of(List<WaitingSearchResponse> responses) {
        return new WaitingListResponse(responses);
    }
}
