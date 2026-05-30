package eum.classroom.domain.assignment.application.usecase;

import eum.classroom.domain.assignment.application.dto.response.SubmissionListResponse;
import eum.classroom.domain.assignment.application.dto.response.SubmissionResponse;
import eum.classroom.domain.assignment.application.repository.SubmissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetSubmissionListUseCase {

    private final SubmissionRepository submissionRepository;

    @Transactional(readOnly = true)
    public SubmissionListResponse getList(Long assignmentId) {
        List<SubmissionResponse> submissions = submissionRepository.findByAssignmentId(assignmentId)
                .stream()
                .map(SubmissionResponse::from)
                .toList();
        return new SubmissionListResponse(submissions);
    }
}
