package eum.classroom.domain.Assignment.application.usecase;

import eum.classroom.domain.Assignment.application.dto.request.AssignmentCreateRequest;
import eum.classroom.domain.Assignment.application.repository.AssignmentRepository;
import eum.classroom.global.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateAssignmentUseCase {

    private final AssignmentRepository assignmentRepository;

    @Transactional
    public ApiResponse createAssignment(AssignmentCreateRequest request) {
    }
}
