package eum.classroom.domain.dto.response;

import eum.classroom.domain.entity.ClassTag;

public record ClassTagResponse(
        String content
) {
    public static ClassTagResponse from(ClassTag classTag) {
        return new ClassTagResponse(
                classTag.getContent()
        );
    }
}
