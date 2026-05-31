package eum.classroom.domain.announcement.application.usecase;

import eum.classroom.domain.announcement.application.exception.AnnouncementNotFoundException;
import eum.classroom.domain.announcement.application.repository.AnnouncementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeleteAnnouncementUseCase {

    private final AnnouncementRepository announcementRepository;

    @Transactional
    public void delete(Long announcementId) {
        if (!announcementRepository.existsById(announcementId)) {
            throw new AnnouncementNotFoundException();
        }
        announcementRepository.deleteById(announcementId);
    }
}
