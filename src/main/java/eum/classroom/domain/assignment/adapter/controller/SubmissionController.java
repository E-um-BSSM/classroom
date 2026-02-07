package eum.classroom.domain.assignment.adapter.controller;

import eum.classroom.domain.assignment.application.dto.request.SubmissionSubmitRequest;
import eum.classroom.domain.assignment.application.dto.response.SubmissionSubmitResponse;
import eum.classroom.domain.assignment.application.usecase.CreateSubmissionUseCase;
import eum.classroom.global.dto.ApiResponse;
import eum.classroom.global.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/classes/assignments/{assignmentId}/submissions")
public class SubmissionController {

    private final CreateSubmissionUseCase createSubmissionUseCase;
    private final JwtUtil jwtUtil;

    @PostMapping
    public ResponseEntity<ApiResponse<SubmissionSubmitResponse>> CreateSubmission(
        @PathVariable Long assignmentId,
        @RequestHeader("Authorization") String authorizationHeader,
        @RequestBody SubmissionSubmitRequest request
    ) {
        String token = authorizationHeader.substring(7);
        String userId = jwtUtil.getUserIdFromToken(token);

        SubmissionSubmitResponse response = createSubmissionUseCase.create(request, assignmentId, userId);

        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(response));
    }
}
