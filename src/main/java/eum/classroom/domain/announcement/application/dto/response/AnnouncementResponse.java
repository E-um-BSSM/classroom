package eum.classroom.domain.announcement.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.classroom.domain.announcement.entity.Announcement;

import java.time.LocalDateTime;

public record AnnouncementResponse(
        Long id,
        @JsonProperty("classroom_id") Long classroomId,
        String title,
        String content,
        @JsonProperty("created_at") LocalDateTime createdAt
) {
    public static AnnouncementResponse from(Announcement announcement) {
        return new AnnouncementResponse(
                announcement.getId(),
                announcement.getClassroomId(),
                announcement.getTitle(),
                announcement.getContent(),
                announcement.getCreatedAt()
        );
    }
}
