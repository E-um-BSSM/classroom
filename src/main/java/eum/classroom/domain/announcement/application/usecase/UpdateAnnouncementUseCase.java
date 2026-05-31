package eum.classroom.domain.announcement.application.usecase;

import eum.classroom.domain.announcement.application.dto.request.AnnouncementRequest;
import eum.classroom.domain.announcement.application.exception.AnnouncementNotFoundException;
import eum.classroom.domain.announcement.application.repository.AnnouncementRepository;
import eum.classroom.domain.announcement.entity.Announcement;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateAnnouncementUseCase {

    private final AnnouncementRepository announcementRepository;

    @Transactional
    public void update(Long announcementId, AnnouncementRequest request) {
        Announcement announcement = announcementRepository.findById(announcementId)
                .orElseThrow(AnnouncementNotFoundException::new);
        announcement.update(request.title(), request.content());
    }
}
