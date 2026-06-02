package eum.classroom.domain.assignment.application.usecase;

import eum.classroom.domain.assignment.application.dto.request.AssignmentCreateRequest;
import eum.classroom.domain.assignment.application.exception.AssignmentNotFoundException;
import eum.classroom.domain.assignment.application.repository.AssignmentRepository;
import eum.classroom.domain.assignment.entity.Assignment;
import eum.classroom.global.authorization.ClassAuthorizationService;
import eum.classroom.global.constclass.ClassroomRole;
import eum.classroom.global.exception.UnauthorizedException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateAssignmentUseCase {

    private final AssignmentRepository assignmentRepository;
    private final ClassAuthorizationService classAuthorizationService;

    @Transactional
    public void updateAssignment(AssignmentCreateRequest request, Long assignmentId, String userId) {
        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(AssignmentNotFoundException::new);

        ClassroomRole role = classAuthorizationService.getRole(assignment.getClassroomId(), userId);
        if (role != ClassroomRole.MENTOR) {
            throw new UnauthorizedException("과제를 수정할 권한이 없습니다.");
        }

        assignment.update(
                request.title(),
                request.description(),
                request.dueDate(),
                request.difficulty()
        );
    }
}
