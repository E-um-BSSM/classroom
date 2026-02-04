package eum.classroom.domain.assignment.application.exception;

public class SubmissionAlreadyExistsException extends RuntimeException {
    public SubmissionAlreadyExistsException() {
        super("해당 사용자께서 해당 과제에 이미 제출하셨습니다.");
    }
}
