package eum.classroom.domain.classroom.application.dto.request;

import eum.classroom.global.constclass.ClassroomStatus;
import org.springframework.web.bind.annotation.BindParam;

import java.util.List;

public record ClassroomSearchRequest(
        Long difficulty,

        List<String> tags,

        ClassroomStatus status,

        @BindParam("is_my_classes")
        Boolean isMyClasses
) {
}
