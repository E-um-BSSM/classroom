package eum.classroom.domain.schedule.application.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.classroom.domain.schedule.entity.ScheduleUserId;

public record ScheduleCheckRequest(
        @JsonProperty("schedule_id")
        Long scheduleId,

        @JsonProperty("user_id")
        String userId
) {
    public ScheduleUserId toEntity () {
        return new ScheduleUserId(this.scheduleId, this.userId);
    }
}
