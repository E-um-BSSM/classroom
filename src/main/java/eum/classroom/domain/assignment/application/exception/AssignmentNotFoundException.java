package eum.classroom.domain.assignment.application.exception;

import eum.classroom.global.exception.AssignmentException;

public class AssignmentNotFoundException extends AssignmentException {
    public AssignmentNotFoundException() {
        super("해당 assignment는 존재하지 않습니다.");
    }
}
