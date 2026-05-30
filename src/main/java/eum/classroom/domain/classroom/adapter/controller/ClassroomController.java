package eum.classroom.domain.classroom.adapter.controller;

import eum.classroom.domain.classroom.application.dto.request.ClassroomCreateRequest;
import eum.classroom.domain.classroom.application.dto.request.ClassroomSearchRequest;
import eum.classroom.domain.classroom.application.dto.response.ClassroomCodeResponse;
import eum.classroom.domain.classroom.application.dto.response.ClassroomCreateResponse;
import eum.classroom.domain.classroom.application.dto.response.ClassroomListResponse;
import eum.classroom.domain.classroom.application.dto.response.ClassroomSearchResponse;
import eum.classroom.domain.classroom.application.usecase.*;
import eum.classroom.global.authorization.RequireClassroomRole;
import eum.classroom.global.constclass.ClassroomRole;
import eum.classroom.global.constclass.ClassroomStatus;
import eum.classroom.global.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/classes")
@RequiredArgsConstructor
public class ClassroomController {

    private final CreateClassroomUseCase createClassroomUseCase;
    private final DeleteClassroomUseCase deleteClassroomUseCase;
    private final GetClassroomUseCase getClassroomUseCase;
    private final GetClassroomListUseCase getClassroomListUseCase;
    private final UpdateClassroomUseCase updateClassroomUseCase;
    private final CreateClassroomCodeUseCase createClassroomCodeUseCase;
    private final GetClassroomCodeUseCase getClassroomCodeUseCase;

    @PostMapping
    public ResponseEntity<ApiResponse<ClassroomCreateResponse>> createClassroom(
            @RequestBody @Valid ClassroomCreateRequest classroomCreateRequest
            ) {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        ClassroomCreateResponse response = createClassroomUseCase.create(classroomCreateRequest, userId);

        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(response));
    }

    @GetMapping("/{classroomId}")
    public ResponseEntity<ApiResponse<ClassroomSearchResponse>> getClassroom(
            @PathVariable Long classroomId
    ) {
        ClassroomSearchResponse response = getClassroomUseCase.get(classroomId);

        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<ClassroomListResponse>> getClassroomList(
            ClassroomSearchRequest searchRequest
    ) {
        ClassroomListResponse response = getClassroomListUseCase.getList(searchRequest);

        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @PatchMapping("/{classroomId}")
    @RequireClassroomRole(ClassroomRole.MENTOR)
    public ResponseEntity<Void> updateClassroom(
            @PathVariable Long classroomId,
            @RequestBody @Valid ClassroomCreateRequest classroomCreateRequest
    ) {
        updateClassroomUseCase.update(classroomCreateRequest, classroomId);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{classroomId}")
    @RequireClassroomRole(ClassroomRole.MENTOR)
    public ResponseEntity<Void> deleteClassroom(
            @PathVariable Long classroomId
    ) {
        deleteClassroomUseCase.delete(classroomId);

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{classroomId}/invite")
    @RequireClassroomRole(ClassroomRole.MENTOR)
    public ResponseEntity<Void> createClassroomCode(
            @PathVariable Long classroomId
    ) {
        createClassroomCodeUseCase.createClassroomCode(classroomId);

        return  ResponseEntity.noContent().build();
    }

    @GetMapping("/{classroomId}/invite")
    @RequireClassroomRole(ClassroomRole.MENTOR)
    public ResponseEntity<ApiResponse<ClassroomCodeResponse>> getClassroomCode(
            @PathVariable Long classroomId
    ) {
        ClassroomCodeResponse response = getClassroomCodeUseCase.getClassroomCode(classroomId);

        return ResponseEntity.ok(ApiResponse.ok(response));
    }
}
