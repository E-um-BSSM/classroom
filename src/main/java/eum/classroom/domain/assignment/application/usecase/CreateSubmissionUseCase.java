package eum.classroom.domain.assignment.application.usecase;

import eum.classroom.domain.assignment.application.dto.request.SubmissionSubmitRequest;
import eum.classroom.domain.assignment.application.dto.response.SubmissionSubmitResponse;
import eum.classroom.domain.assignment.application.exception.SubmissionAlreadyExistsException;
import eum.classroom.domain.assignment.application.repository.SubmissionRepository;
import eum.classroom.domain.assignment.entity.Submission;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateSubmissionUseCase {

    private final SubmissionRepository submissionRepository;

    @Transactional
    public SubmissionSubmitResponse create(SubmissionSubmitRequest request, Long assignmentId, String userId) {
        if (submissionRepository.existsByAssignmentIdAndUserId(assignmentId, userId)) {
            throw new SubmissionAlreadyExistsException();
        }

        Submission submission = request.toEntity(assignmentId, userId);

        submissionRepository.save(submission);

        return new SubmissionSubmitResponse(submission.getId());
    }
}
