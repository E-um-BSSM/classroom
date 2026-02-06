package eum.classroom.domain.member.application.exception;

public class ClassroomMemberNotFoundException extends RuntimeException {
    public ClassroomMemberNotFoundException() {
        super("해당 Member는 존재하지 않습니다.");
    }
}
