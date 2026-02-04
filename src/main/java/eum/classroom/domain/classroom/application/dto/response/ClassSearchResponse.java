package eum.classroom.domain.classroom.application.dto.response;

import java.util.List;

public record ClassSearchResponse(
        Long classId,
        String title,
        String classCode,
        String description,
        List<String> tags,
        Long difficulty,
        String createdBy
) {
}
