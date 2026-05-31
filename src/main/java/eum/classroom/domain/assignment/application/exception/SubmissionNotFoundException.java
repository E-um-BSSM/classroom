package eum.classroom.domain.assignment.application.exception;

public class SubmissionNotFoundException extends RuntimeException {
    public SubmissionNotFoundException() {
        super("Submission not found");
    }
}
