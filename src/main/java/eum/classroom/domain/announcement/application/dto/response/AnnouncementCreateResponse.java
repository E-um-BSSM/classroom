package eum.classroom.domain.announcement.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.classroom.domain.announcement.entity.Announcement;

public record AnnouncementCreateResponse(
        @JsonProperty("announcement_id") Long announcementId
) {
    public static AnnouncementCreateResponse from(Announcement announcement) {
        return new AnnouncementCreateResponse(announcement.getId());
    }
}
