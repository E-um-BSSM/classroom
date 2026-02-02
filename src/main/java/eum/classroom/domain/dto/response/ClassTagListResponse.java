package eum.classroom.domain.dto.response;

import java.util.List;

public record ClassTagListResponse (
        List<ClassTagResponse> classTags
) {
    public static ClassTagListResponse of(List<ClassTagResponse> classTags) {
        return new ClassTagListResponse(
                classTags
        );
    }
}
