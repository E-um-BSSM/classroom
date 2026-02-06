package eum.classroom.domain.classroom.application.exception;

import eum.classroom.global.exception.ClassroomException;

public class ClassroomNotFoundException extends ClassroomException {
    public ClassroomNotFoundException() {
    super("해당 Classroom은 존재하지 않습니다.");
  }
}
