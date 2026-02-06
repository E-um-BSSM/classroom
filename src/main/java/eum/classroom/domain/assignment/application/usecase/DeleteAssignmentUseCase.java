package eum.classroom.domain.assignment.application.usecase;

import eum.classroom.domain.assignment.application.exception.AssignmentNotFoundException;
import eum.classroom.domain.assignment.application.repository.AssignmentRepository;
import eum.classroom.domain.assignment.entity.Assignment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeleteAssignmentUseCase {

    private final AssignmentRepository assignmentRepository;

    @Transactional
    public void deleteAssignment(Long assignmentId) {
        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(AssignmentNotFoundException::new);

        assignmentRepository.deleteById(assignmentId);
    }
}
