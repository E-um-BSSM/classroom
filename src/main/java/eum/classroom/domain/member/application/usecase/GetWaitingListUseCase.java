package eum.classroom.domain.member.application.usecase;

import eum.classroom.domain.member.application.dto.response.WaitingListResponse;
import eum.classroom.domain.member.application.dto.response.WaitingSearchResponse;
import eum.classroom.domain.member.application.repository.WaitingListRepository;
import eum.classroom.domain.member.entity.WaitingList;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetWaitingListUseCase {

    private final WaitingListRepository waitingListRepository;

    @Transactional(readOnly = true)
    public WaitingListResponse getWaitingList(Long classroomId) {
        List<WaitingList> waitings = waitingListRepository.findAllByIdClassroomId(classroomId);
        List<WaitingSearchResponse> waitingList = waitings.stream().map(WaitingSearchResponse::from).toList();
        WaitingListResponse waitingListResponse = new WaitingListResponse(waitingList);

        return waitingListResponse;
    }
}
