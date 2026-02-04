package eum.classroom.domain.classroom.application.dto.request;

import eum.classroom.domain.classroom.entity.ClassStatus;

import java.util.List;

public record ClassCreateRequest(
        String title,
        String description,
        Long difficulty,
        List<String> tags,
        ClassStatus status
) {
}
