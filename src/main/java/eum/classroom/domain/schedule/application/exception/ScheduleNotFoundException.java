package eum.classroom.domain.schedule.application.exception;

import eum.classroom.global.exception.ScheduleException;

public class ScheduleNotFoundException extends ScheduleException {
    public ScheduleNotFoundException() {
        super("해당 schedule은 존재하지 않습니다.");
    }
}
