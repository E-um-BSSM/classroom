package eum.classroom.domain.schedule.application.exception;

public class ScheduleNotFoundException extends RuntimeException {
    public ScheduleNotFoundException() {
        super("해당 schedule은 존재하지 않습니다.");
    }
}
