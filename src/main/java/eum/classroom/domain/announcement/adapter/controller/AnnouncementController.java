package eum.classroom.domain.announcement.adapter.controller;

import eum.classroom.domain.announcement.application.dto.request.AnnouncementRequest;
import eum.classroom.domain.announcement.application.dto.response.AnnouncementCreateResponse;
import eum.classroom.domain.announcement.application.dto.response.AnnouncementListResponse;
import eum.classroom.domain.announcement.application.dto.response.AnnouncementResponse;
import eum.classroom.domain.announcement.application.usecase.*;
import eum.classroom.global.authorization.RequireClassroomRole;
import eum.classroom.global.constclass.ClassroomRole;
import eum.classroom.global.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/classes/{classroomId}/announcements")
@RequiredArgsConstructor
public class AnnouncementController {

    private final CreateAnnouncementUseCase createAnnouncementUseCase;
    private final GetAnnouncementListUseCase getAnnouncementListUseCase;
    private final GetAnnouncementUseCase getAnnouncementUseCase;
    private final UpdateAnnouncementUseCase updateAnnouncementUseCase;
    private final DeleteAnnouncementUseCase deleteAnnouncementUseCase;

    @PostMapping
    @RequireClassroomRole(ClassroomRole.MENTOR)
    public ResponseEntity<ApiResponse<AnnouncementCreateResponse>> create(
            @PathVariable Long classroomId,
            @RequestBody @Valid AnnouncementRequest request
    ) {
        AnnouncementCreateResponse response = createAnnouncementUseCase.create(request, classroomId);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<AnnouncementListResponse>> getList(
            @PathVariable Long classroomId
    ) {
        AnnouncementListResponse response = getAnnouncementListUseCase.getList(classroomId);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @GetMapping("/{announcementId}")
    public ResponseEntity<ApiResponse<AnnouncementResponse>> get(
            @PathVariable Long classroomId,
            @PathVariable Long announcementId
    ) {
        AnnouncementResponse response = getAnnouncementUseCase.get(announcementId);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @PatchMapping("/{announcementId}")
    @RequireClassroomRole(ClassroomRole.MENTOR)
    public ResponseEntity<Void> update(
            @PathVariable Long classroomId,
            @PathVariable Long announcementId,
            @RequestBody @Valid AnnouncementRequest request
    ) {
        updateAnnouncementUseCase.update(announcementId, request);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{announcementId}")
    @RequireClassroomRole(ClassroomRole.MENTOR)
    public ResponseEntity<Void> delete(
            @PathVariable Long classroomId,
            @PathVariable Long announcementId
    ) {
        deleteAnnouncementUseCase.delete(announcementId);
        return ResponseEntity.noContent().build();
    }
}
