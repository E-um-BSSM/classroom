package eum.classroom.domain.classroom.application.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.classroom.domain.classroom.entity.Classroom;
import eum.classroom.global.constclass.AccessScope;
import eum.classroom.global.constclass.ClassroomStatus;

import java.util.List;

public record ClassroomCreateRequest(
        String title,

        String description,

        Long difficulty,

        List<String> tags,

        @JsonProperty("access_scope")
        AccessScope accessScope,

        ClassroomStatus status
) {
    public Classroom toEntity(String createdBy) {
        return Classroom.builder()
                .title(this.title)
                .description(this.description)
                .difficulty(this.difficulty)
                .accessScope(accessScope)
                .classroomStatus(this.status)
                .createdBy(createdBy)
                .build();
    }
}
