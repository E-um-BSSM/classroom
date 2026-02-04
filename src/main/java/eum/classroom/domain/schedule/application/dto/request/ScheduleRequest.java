package eum.classroom.domain.schedule.application.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.classroom.domain.schedule.entity.Schedule;
import jakarta.validation.constraints.NotNull;

import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;

/**
 * Schedule Create or Update
 */
public record ScheduleRequest(
        @NotNull
        String title,

        String description,

        @NotNull
        @JsonProperty("start_at")
        String startAt,

        @NotNull
        @JsonProperty("end_at")
        String endAt,

        @NotNull
        String location,

        @NotNull
        String status
) {
        public Schedule toEntity(Long classroomId) {
                ScheduleTime time = ScheduleTime.from(this);

                return Schedule.builder()
                        .classroomId(classroomId)
                        .title(this.title)
                        .description(this.description)
                        .status(this.status)
                        .startTime(time.start())
                        .endTime(time.end())
                        .location(this.location)
                        .build();
        }
}
