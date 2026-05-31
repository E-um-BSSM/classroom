package eum.classroom.domain.announcement.application.usecase;

import eum.classroom.domain.announcement.application.dto.response.AnnouncementListResponse;
import eum.classroom.domain.announcement.application.dto.response.AnnouncementResponse;
import eum.classroom.domain.announcement.application.repository.AnnouncementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetAnnouncementListUseCase {

    private final AnnouncementRepository announcementRepository;

    @Transactional(readOnly = true)
    public AnnouncementListResponse getList(Long classroomId) {
        List<AnnouncementResponse> list = announcementRepository
                .findByClassroomIdOrderByCreatedAtDesc(classroomId)
                .stream()
                .map(AnnouncementResponse::from)
                .toList();
        return new AnnouncementListResponse(list);
    }
}
