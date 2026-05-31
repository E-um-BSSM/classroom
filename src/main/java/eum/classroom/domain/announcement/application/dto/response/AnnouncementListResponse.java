package eum.classroom.domain.announcement.application.dto.response;

import java.util.List;

public record AnnouncementListResponse(List<AnnouncementResponse> announcements) {
}
