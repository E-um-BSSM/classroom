package eum.classroom.domain.schedule.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.classroom.domain.schedule.entity.Schedule;

public record ScheduleCreateResponse(
        @JsonProperty("schedule_id")
        Long scheduleId
) {
    public static ScheduleCreateResponse from(Schedule schedule) {
        return new ScheduleCreateResponse(schedule.getId());
    }
}
