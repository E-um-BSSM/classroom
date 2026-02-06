package eum.classroom.domain.member.application.usecase;

import eum.classroom.domain.member.application.dto.response.MemberAcceptResponse;
import eum.classroom.domain.member.application.exception.WaitingListNotFoundException;
import eum.classroom.domain.member.application.repository.ClassroomMemberRepository;
import eum.classroom.domain.member.application.repository.WaitingListRepository;
import eum.classroom.domain.member.entity.ClassroomMember;
import eum.classroom.domain.member.entity.ClassroomMemberId;
import eum.classroom.domain.member.entity.WaitingList;
import eum.classroom.domain.member.entity.WaitingListId;
import eum.classroom.global.constclass.ClassroomRole;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AcceptMemberUseCase {

    private final WaitingListRepository waitingListRepository;
    private final ClassroomMemberRepository classroomMemberRepository;

    @Transactional
    public MemberAcceptResponse accept(Long classroomId, String userId) {
        WaitingListId waitingListId = new WaitingListId(classroomId, userId);

        WaitingList waitingList = waitingListRepository.findById(waitingListId)
                .orElseThrow(WaitingListNotFoundException::new);

        waitingListRepository.deleteById(waitingListId);

        ClassroomMemberId memberId = new ClassroomMemberId(classroomId, userId);
        ClassroomMember member = ClassroomMember.builder()
                .id(memberId)
                .role(ClassroomRole.MENTEE)
                .build();

        ClassroomMember savedMember = classroomMemberRepository.save(member);

        return new MemberAcceptResponse(savedMember.getJoinedAt());
    }
}
