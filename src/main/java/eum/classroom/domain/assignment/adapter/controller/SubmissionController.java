package eum.classroom.domain.assignment.adapter.controller;

import eum.classroom.domain.assignment.application.dto.request.SubmissionSubmitRequest;
import eum.classroom.domain.assignment.application.dto.response.SubmissionSubmitResponse;
import eum.classroom.domain.assignment.application.usecase.CreateSubmissionUseCase;
import eum.classroom.global.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/classes/assignments/{assignmentId}/submissions")
public class SubmissionController {

    private final CreateSubmissionUseCase createSubmissionUseCase;

    @PostMapping
    public ResponseEntity<ApiResponse<SubmissionSubmitResponse>> CreateSubmission(
        @PathVariable Long assignmentId,
        @RequestBody SubmissionSubmitRequest request
    ) {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        SubmissionSubmitResponse response = createSubmissionUseCase.create(request, assignmentId, userId);

        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(response));
    }
}
