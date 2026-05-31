package eum.classroom.domain.classroom.application.dto.response;

import java.util.List;

public record ClassroomListResponse(
        List<ClassroomSearchResponse> classrooms
) {
    public static ClassroomListResponse of(List<ClassroomSearchResponse> responses) {
        return new ClassroomListResponse(responses);
    }
}
