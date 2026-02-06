package eum.classroom.domain.schedule.application.exception;

import eum.classroom.global.exception.ScheduleException;

public class ScheduleUserNotFoundException extends ScheduleException {
    public ScheduleUserNotFoundException() {
        super("해당 Schedule_User가 존재하지 않습니다.");
    }
}
