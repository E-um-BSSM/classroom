package eum.classroom.domain.classroom.application.dto.response;

import java.util.List;

public record ClassroomSearchResponse(
        Long classroomId,
        String title,
        String classroomCode,
        String description,
        List<String> tags,
        Long difficulty,
        String createdBy
) {
}
