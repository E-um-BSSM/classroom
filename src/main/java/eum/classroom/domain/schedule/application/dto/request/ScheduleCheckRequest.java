package eum.classroom.domain.schedule.application.dto.request;

import eum.classroom.domain.schedule.entity.ScheduleUserId;

public record ScheduleCheckRequest(
        Long scheduleId,
        String userId
) {
    public ScheduleUserId toEntity () {
        return new ScheduleUserId(this.scheduleId, this.userId);
    }
}
