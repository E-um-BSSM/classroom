package eum.classroom.domain.assignment.application.usecase;

import eum.classroom.domain.assignment.application.exception.SubmissionNotFoundException;
import eum.classroom.domain.assignment.application.repository.SubmissionRepository;
import eum.classroom.domain.assignment.entity.Submission;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeleteSubmissionUseCase {

    private final SubmissionRepository submissionRepository;

    @Transactional
    public void delete(Long submissionId, String userId) {
        Submission submission = submissionRepository.findById(submissionId)
                .orElseThrow(SubmissionNotFoundException::new);

        if (!submission.getUserId().equals(userId)) {
            throw new SecurityException("Cannot delete another user's submission");
        }

        submissionRepository.delete(submission);
    }
}
