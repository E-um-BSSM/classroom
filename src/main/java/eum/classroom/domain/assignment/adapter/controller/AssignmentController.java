package eum.classroom.domain.assignment.adapter.controller;

import eum.classroom.domain.assignment.application.dto.request.AssignmentCreateRequest;
import eum.classroom.domain.assignment.application.dto.response.AssignmentCreateResponse;
import eum.classroom.domain.assignment.application.dto.response.AssignmentListResponse;
import eum.classroom.domain.assignment.application.usecase.CreateAssignmentUseCase;
import eum.classroom.domain.assignment.application.usecase.DeleteAssignmentUseCase;
import eum.classroom.domain.assignment.application.usecase.GetAssignmentListUseCase;
import eum.classroom.domain.assignment.application.usecase.UpdateAssignmentUseCase;
import eum.classroom.global.authorization.RequireClassroomRole;
import eum.classroom.global.constclass.ClassroomRole;
import eum.classroom.global.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/classes")
@RequiredArgsConstructor
public class AssignmentController {

    private final CreateAssignmentUseCase createAssignmentUseCase;
    private final DeleteAssignmentUseCase deleteAssignmentUseCase;
    private final GetAssignmentListUseCase getAssignmentListUseCase;
    private final UpdateAssignmentUseCase updateAssignmentUseCase;

    @PostMapping("/{classroomId}/assignments")
    @RequireClassroomRole(ClassroomRole.MENTOR)
    public ResponseEntity<ApiResponse<AssignmentCreateResponse>> createAssignment(
            @PathVariable Long classroomId,
            @RequestBody @Valid AssignmentCreateRequest assignmentCreateRequest
            ) {
        AssignmentCreateResponse response = createAssignmentUseCase.createAssignment(assignmentCreateRequest, classroomId);

        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(response));
    }

    @GetMapping("/{classroomId}/assignments")
    public ResponseEntity<ApiResponse<AssignmentListResponse>> getAssignmentList(
            @PathVariable Long classroomId
    ) {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        AssignmentListResponse response = getAssignmentListUseCase.getListAssignment(classroomId, userId);

        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @PatchMapping("/assignments/{assignmentId}")
    public ResponseEntity<Void> updateAssignment(
            @PathVariable Long assignmentId,
            @RequestBody @Valid AssignmentCreateRequest assignmentCreateRequest
    ) {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        updateAssignmentUseCase.updateAssignment(assignmentCreateRequest, assignmentId, userId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/assignments/{assignmentId}")
    public ResponseEntity<Void> deleteAssignment(
            @PathVariable Long assignmentId
    ) {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        deleteAssignmentUseCase.deleteAssignment(assignmentId, userId);
        return ResponseEntity.noContent().build();
    }
}
