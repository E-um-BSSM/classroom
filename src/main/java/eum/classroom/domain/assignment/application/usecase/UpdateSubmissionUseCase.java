package eum.classroom.domain.assignment.application.usecase;

import eum.classroom.domain.assignment.application.dto.request.SubmissionFeedbackRequest;
import eum.classroom.domain.assignment.application.exception.SubmissionNotFoundException;
import eum.classroom.domain.assignment.application.repository.SubmissionRepository;
import eum.classroom.domain.assignment.entity.Submission;
import eum.classroom.global.authorization.ClassAuthorizationService;
import eum.classroom.global.constclass.ClassroomRole;
import eum.classroom.global.exception.UnauthorizedException;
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
        if (role != ClassroomRole.MENTOR) {
            throw new UnauthorizedException("Only mentors can provide feedback");
        }

        Submission submission = submissionRepository.findById(submissionId)
                .orElseThrow(SubmissionNotFoundException::new);

        submission.applyFeedback(request.feedback(), request.score().intValue());
    }
}
