package eum.classroom.domain.dto.response;

import eum.classroom.domain.entity.ClassRoom;

import java.time.LocalDateTime;
import java.util.List;

public record ClassResponse(
        Long classRoomId,
        String title,
        String classRoomCode,
        String description,
        List<ClassTagListResponse> classTags,
        Long difficulty,
        String created_by
) {
    public static ClassResponse of(ClassRoom classRoom, List<ClassTagListResponse> classTags) {
        return new ClassResponse(
                classRoom.getId(),
                classRoom.getTitle(),
                classRoom.getClassRoomCode(),
                classRoom.getDescription(),
                classTags,
                classRoom.getDifficultyLevel(),
                classRoom.getCreatedBy()
        );
    }
}
