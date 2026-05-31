package eum.classroom.domain.member.application.usecase;

import eum.classroom.domain.member.application.dto.response.ClassroomJoinResponse;
import eum.classroom.domain.member.application.exception.WaitingListNotFoundException;
import eum.classroom.domain.member.application.repository.WaitingListRepository;
import eum.classroom.domain.member.entity.WaitingList;
import eum.classroom.domain.member.entity.WaitingListId;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DisagreeMemberUseCase {

    private final WaitingListRepository waitingListRepository;

    @Transactional
    public void disagree(Long classroomId, String userId) {
        WaitingListId id = new WaitingListId(classroomId, userId);

        WaitingList waitingList = waitingListRepository.findById(id)
                .orElseThrow(WaitingListNotFoundException::new);

        waitingListRepository.deleteById(id);
    }
}
