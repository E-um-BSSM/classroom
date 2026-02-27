package eum.classroom.domain.classroom.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ClassroomCodeResponse(
        @JsonProperty("classroom_code")
        String classroomCode
) {
    public static ClassroomCodeResponse from(String classroomCode) {
        return new ClassroomCodeResponse(classroomCode);
    }
}
