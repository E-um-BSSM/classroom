package eum.classroom.domain.schedule.application.dto.response;

import java.util.List;

public record ScheduleListResponse(
        List<ScheduleResponse> schedules
) {
    public static ScheduleListResponse of(List<ScheduleResponse> responses) {
        return new ScheduleListResponse(
            responses
        );
    }
}
