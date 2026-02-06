package eum.classroom.domain.schedule.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.classroom.domain.schedule.entity.ScheduleUser;

public record ScheduleCheckResponse(
        @JsonProperty("is_possible")
        Boolean isPossible
) {
    public static ScheduleCheckResponse from(ScheduleUser scheduleUser) {
        return new ScheduleCheckResponse(scheduleUser.getIsPossible());
    }
}
