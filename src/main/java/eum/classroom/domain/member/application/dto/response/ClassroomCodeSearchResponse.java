package eum.classroom.domain.member.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ClassroomCodeSearchResponse(
        @JsonProperty("classroom_code")
        String classroomCode
) {
}
