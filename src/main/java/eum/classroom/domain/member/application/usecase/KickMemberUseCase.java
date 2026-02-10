package eum.classroom.domain.member.application.usecase;

import eum.classroom.domain.member.application.exception.ClassroomMemberNotFoundException;
import eum.classroom.domain.member.application.repository.ClassroomMemberRepository;
import eum.classroom.domain.member.entity.ClassroomMember;
import eum.classroom.domain.member.entity.ClassroomMemberId;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class KickMemberUseCase {

    private final ClassroomMemberRepository classroomMemberRepository;

    @Transactional
    public void kick(Long classroomId, String userId) {
        ClassroomMemberId id = new ClassroomMemberId(classroomId, userId);

        ClassroomMember member = classroomMemberRepository.findById(id)
                .orElseThrow(ClassroomMemberNotFoundException::new);

        classroomMemberRepository.deleteById(id);
    }
}
