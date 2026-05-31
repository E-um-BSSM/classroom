package eum.classroom.domain.schedule.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.classroom.domain.schedule.entity.Schedule;
import java.time.format.DateTimeFormatter;

public record ScheduleResponse(
        @JsonProperty("schedule_id")
        Long scheduleId,

        @JsonProperty("classroom_id")
        Long classroomId,

        String title,

        String description,

        String location,

        String status,

        @JsonProperty("start_at")
        String startAt,

        @JsonProperty("end_at")
        String endAt,

        @JsonProperty("created_at")
        String createdAt,

        @JsonProperty("updated_at")
        String updatedAt
) {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    public static ScheduleResponse from(Schedule schedule) {
        return new ScheduleResponse(
                schedule.getId(),
                schedule.getClassroomId(),
                schedule.getTitle(),
                schedule.getDescription(),
                schedule.getLocation(),
                schedule.getStatus(),
                schedule.getStartTime().format(FORMATTER),
                schedule.getEndTime().format(FORMATTER),
                schedule.getCreatedAt().format(FORMATTER),
                schedule.getUpdatedAt().format(FORMATTER)
        );
    }
}
