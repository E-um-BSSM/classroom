package eum.classroom.domain.classroom.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.classroom.domain.classroom.entity.Classroom;
import eum.classroom.domain.classroom.entity.ClassroomTag;

import java.util.List;
import java.util.stream.Collectors;

public record ClassroomSearchResponse(
        @JsonProperty("classroom_id")
        Long classroomId,

        String title,

        @JsonProperty("classroom_code")
        String classroomCode,

        String description,

        List<String> tags,

        Long difficulty,

        @JsonProperty("created_by")
        String createdBy
) {
    public static ClassroomSearchResponse from(Classroom classroom) {

        List<String> tags = classroom.getClassroomTags().stream().map(ClassroomTag::getContent).collect(Collectors.toList());

        return new ClassroomSearchResponse(
                classroom.getId(),
                classroom.getTitle(),
                classroom.getClassroomCode(),
                classroom.getDescription(),
                tags,
                classroom.getDifficulty(),
                classroom.getCreatedBy()
        );
    }
}
