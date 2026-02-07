package eum.classroom.global.authorization;


import eum.classroom.domain.member.application.exception.ClassroomMemberNotFoundException;
import eum.classroom.domain.member.application.repository.ClassroomMemberRepository;
import eum.classroom.domain.member.entity.ClassroomMember;
import eum.classroom.domain.member.entity.ClassroomMemberId;
import eum.classroom.global.constclass.ClassroomRole;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ClassAuthorizationService {

    private final ClassroomMemberRepository classroomMemberRepository;

    public ClassroomMember getMember(Long classroomId, String userId) {
        ClassroomMemberId classroomMemberId = new ClassroomMemberId(classroomId, userId);
        ClassroomMember member = classroomMemberRepository.findById(classroomMemberId)
                .orElseThrow(ClassroomMemberNotFoundException::new);

        return member;
    }

    public ClassroomRole getRole(Long classroomId, String userId) {
        ClassroomMember member = getMember(classroomId, userId);

        return member.getRole();
    }
}
