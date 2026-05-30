package eum.classroom.domain.announcement.application.usecase;

import eum.classroom.domain.announcement.application.dto.request.AnnouncementRequest;
import eum.classroom.domain.announcement.application.dto.response.AnnouncementCreateResponse;
import eum.classroom.domain.announcement.application.repository.AnnouncementRepository;
import eum.classroom.domain.announcement.entity.Announcement;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateAnnouncementUseCase {

    private final AnnouncementRepository announcementRepository;

    @Transactional
    public AnnouncementCreateResponse create(AnnouncementRequest request, Long classroomId) {
        Announcement announcement = Announcement.builder()
                .classroomId(classroomId)
                .title(request.title())
                .content(request.content())
                .build();
        Announcement saved = announcementRepository.save(announcement);
        return AnnouncementCreateResponse.from(saved);
    }
}
