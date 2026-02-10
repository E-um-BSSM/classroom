package eum.classroom.domain.assignment.application.usecase;

import eum.classroom.domain.assignment.application.dto.response.AssignmentListResponse;
import eum.classroom.domain.assignment.application.dto.response.AssignmentSearchResponse;
import eum.classroom.domain.assignment.application.repository.AssignmentRepository;
import eum.classroom.domain.assignment.application.repository.SubmissionRepository;
import eum.classroom.domain.assignment.entity.Assignment;
import eum.classroom.domain.assignment.entity.Submission;
import eum.classroom.domain.assignment.entity.SubmissionStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetAssignmentListUseCase {

    private final AssignmentRepository assignmentRepository;
    private final SubmissionRepository submissionRepository;

    @Transactional(readOnly = true)
    public AssignmentListResponse getListAssignment(Long classroomId, String userId) {
        List<Assignment> assignments = assignmentRepository.findByClassroomId(classroomId);
        List<AssignmentSearchResponse> assignmentList = assignments.stream().map(assignment -> {
            SubmissionStatus status = submissionRepository.findByAssignmentIdAndUserId(assignment.getId(), userId).map(Submission::getStatus)
                    .orElse(SubmissionStatus.NOT_SUBMITTED);
            return AssignmentSearchResponse.from(status, assignment);
        }).toList();
        AssignmentListResponse assignmentListResponse = new AssignmentListResponse(assignmentList);
        return assignmentListResponse;
    }
}
