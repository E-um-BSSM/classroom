package eum.classroom.domain.announcement.application.exception;

import eum.classroom.global.exception.ClassroomException;

public class AnnouncementNotFoundException extends ClassroomException {
    public AnnouncementNotFoundException() {
        super("해당 공지사항이 존재하지 않습니다.");
    }
}
