package eum.classroom.domain.assignment.application.usecase;

import eum.classroom.domain.assignment.application.dto.request.SubmissionFeedbackRequest;
import eum.classroom.domain.assignment.application.repository.SubmissionRepository;
import eum.classroom.domain.member.application.exception.ClassroomMemberNotFoundException;
import eum.classroom.domain.member.application.repository.ClassroomMemberRepository;
import eum.classroom.domain.member.entity.ClassroomMember;
import eum.classroom.domain.member.entity.ClassroomMemberId;
import eum.classroom.global.authorization.ClassAuthorizationService;
import eum.classroom.global.constclass.ClassroomRole;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateSubmissionUseCase {

    private final SubmissionRepository submissionRepository;
    private final ClassAuthorizationService classAuthorizationService;

    @Transactional
    public void update(SubmissionFeedbackRequest request, Long classroomId, Long submissionId, String userId) {
        ClassroomRole role = classAuthorizationService.getRole(classroomId, userId);
    }
}
