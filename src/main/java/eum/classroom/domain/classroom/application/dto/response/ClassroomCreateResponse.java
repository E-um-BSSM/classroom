package eum.classroom.domain.classroom.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.classroom.domain.classroom.entity.Classroom;

public record ClassroomCreateResponse(
        @JsonProperty("classroom_id")
        Long classroomId
) {
    public static ClassroomCreateResponse from(Classroom classroom) {
        return new ClassroomCreateResponse(classroom.getId());
    }
}