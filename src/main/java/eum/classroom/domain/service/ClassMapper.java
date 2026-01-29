package eum.classroom.domain.service;

import eum.classroom.domain.dto.response.ClassResponse;
import eum.classroom.domain.entity.ClassRoom;
import eum.classroom.domain.entity.ClassTag;

public final class ClassMapper {

    private ClassMapper() {}

    public static ClassResponse toResponse(ClassRoom classRoom) {
        return new ClassResponse(
                classRoom.getId(),
                classRoom.getTitle(),
                classRoom.getClassRoomCode(),
                classRoom.getDescription(),
                classRoom.getClassTags().stream()
                        .map(ClassTag::getContent)
                        .toList(),
                classRoom.getDifficultyLevel(),
                classRoom.getCreatedAt()
        );
    }
}
