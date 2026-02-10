package eum.classroom.domain.assignment.application.usecase;

import eum.classroom.domain.assignment.application.dto.request.AssignmentCreateRequest;
import eum.classroom.domain.assignment.application.dto.response.AssignmentCreateResponse;
import eum.classroom.domain.assignment.application.repository.AssignmentRepository;
import eum.classroom.domain.assignment.entity.Assignment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateAssignmentUseCase {

    private final AssignmentRepository assignmentRepository;

    @Transactional
    public AssignmentCreateResponse createAssignment(AssignmentCreateRequest request, Long classroomId) {
        Assignment assignment = request.toEntity(classroomId);
        Assignment savedAssignment = assignmentRepository.save(assignment);
        return AssignmentCreateResponse.from(savedAssignment);
    }
}
