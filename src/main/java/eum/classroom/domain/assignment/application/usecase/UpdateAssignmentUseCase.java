package eum.classroom.domain.assignment.application.usecase;

import eum.classroom.domain.assignment.application.dto.request.AssignmentCreateRequest;
import eum.classroom.domain.assignment.application.exception.AssignmentNotFoundException;
import eum.classroom.domain.assignment.application.repository.AssignmentRepository;
import eum.classroom.domain.assignment.entity.Assignment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateAssignmentUseCase {

    private final AssignmentRepository assignmentRepository;

    @Transactional
    public void updateAssignment(AssignmentCreateRequest request, Long classroomId, Long assignmentId) {
        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(AssignmentNotFoundException::new);

        assignment.update(
                request.title(),
                request.description(),
                request.dueDate(),
                request.difficulty()
        );
    }
}
