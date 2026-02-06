package eum.classroom.domain.member.application.dto.response;

import java.util.List;

public record WaitingListResponse(
        List<WaitingSearchResponse> waitingList
) {
    public static WaitingListResponse of(List<WaitingSearchResponse> responses) {
        return new WaitingListResponse(responses);
    }
}
