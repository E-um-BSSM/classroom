package eum.classroom.domain.assignment.adapter.controller;

import eum.classroom.domain.assignment.application.dto.request.SubmissionFeedbackRequest;
import eum.classroom.domain.assignment.application.dto.request.SubmissionSubmitRequest;
import eum.classroom.domain.assignment.application.dto.response.SubmissionListResponse;
import eum.classroom.domain.assignment.application.dto.response.SubmissionSubmitResponse;
import eum.classroom.domain.assignment.application.usecase.*;
import eum.classroom.global.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/classes/{classroomId}/assignments/{assignmentId}/submissions")
public class SubmissionController {

    private final CreateSubmissionUseCase createSubmissionUseCase;
    private final GetSubmissionListUseCase getSubmissionListUseCase;
    private final UpdateSubmissionUseCase updateSubmissionUseCase;
    private final DeleteSubmissionUseCase deleteSubmissionUseCase;

    @PostMapping
    public ResponseEntity<ApiResponse<SubmissionSubmitResponse>> create(
            @PathVariable Long classroomId,
            @PathVariable Long assignmentId,
            @RequestBody @Valid SubmissionSubmitRequest request
    ) {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        SubmissionSubmitResponse response = createSubmissionUseCase.create(request, assignmentId, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<SubmissionListResponse>> getList(
            @PathVariable Long classroomId,
            @PathVariable Long assignmentId
    ) {
        SubmissionListResponse response = getSubmissionListUseCase.getList(assignmentId);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @PatchMapping("/{submissionId}")
    public ResponseEntity<Void> feedback(
            @PathVariable Long classroomId,
            @PathVariable Long assignmentId,
            @PathVariable Long submissionId,
            @RequestBody @Valid SubmissionFeedbackRequest request
    ) {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        updateSubmissionUseCase.update(request, classroomId, submissionId, userId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{submissionId}")
    public ResponseEntity<Void> delete(
            @PathVariable Long classroomId,
            @PathVariable Long assignmentId,
            @PathVariable Long submissionId
    ) {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        deleteSubmissionUseCase.delete(submissionId, userId);
        return ResponseEntity.noContent().build();
    }
}
