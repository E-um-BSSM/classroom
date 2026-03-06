package eum.classroom.domain.classroom.application.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.classroom.global.constclass.ClassroomStatus;

import java.util.List;

public record ClassroomSearchRequest(
        Long difficulty,

        List<String> tags,

        ClassroomStatus status,

        @JsonProperty("is_my_classes")
        Boolean isMyClasses
) {
}
