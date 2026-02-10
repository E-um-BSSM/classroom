package eum.classroom.domain.member.application.exception;

import eum.classroom.global.exception.MemberException;

public class ClassroomMemberNotFoundException extends MemberException {
    public ClassroomMemberNotFoundException() {
        super("해당 멤버는 존재하지 않습니다.");
    }
}
