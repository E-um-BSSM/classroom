package eum.classroom.domain.schedule.application.dto.request;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public record ScheduleTime(
        LocalDateTime start,
        LocalDateTime end
) {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    public static ScheduleTime from(ScheduleRequest request) {
        LocalDateTime start = LocalDateTime.parse(request.startAt(), FORMATTER);
        LocalDateTime end = LocalDateTime.parse(request.endAt(), FORMATTER);

        if (!end.isAfter(start)) {
            throw new IllegalArgumentException("마감 기간이 시작 기간보다 뒤에 있어야합니다!");
        }

        return new ScheduleTime(start, end);
    }
}
