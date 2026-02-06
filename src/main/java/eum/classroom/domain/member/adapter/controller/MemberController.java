package eum.classroom.domain.member.adapter.controller;

import eum.classroom.domain.member.application.dto.request.MemberRequest;
import eum.classroom.domain.member.application.dto.response.ClassroomJoinResponse;
import eum.classroom.domain.member.application.dto.response.WaitingListResponse;
import eum.classroom.domain.member.application.usecase.*;
import eum.classroom.global.dto.ApiResponse;
import eum.classroom.global.util.JwtUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("classes/{classroomId}")
@RequiredArgsConstructor
public class MemberController {

    private final AcceptMemberUseCase acceptMemberUseCase;
    private final CancelJoinClassroomUseCase cancelJoinClassroomUseCase;
    private final DisagreeMemberUseCase disagreeMemberUseCase;
    private final GetWaitingListUseCase getWaitingListUseCase;
    private final JoinClassroomUseCase joinClassroomUseCase;
    private final KickMemberUseCase kickMemberUseCase;
    private final JwtUtil jwtUtil;

    @PostMapping("/join")
    public ResponseEntity<ApiResponse<ClassroomJoinResponse>> joinClassroom(
            @PathVariable Long classroomId,
            @RequestHeader("Authorization") String authorizationHeader
    ) {
        String token = authorizationHeader.substring(7);
        String userId = jwtUtil.getUserIdFromToken(token);

        ClassroomJoinResponse response = joinClassroomUseCase.join(classroomId, userId);

        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(response));
    }

    @DeleteMapping("/join")
    public ResponseEntity<Void> cancelJoinClassroom(
            @PathVariable Long classroomId,
            @RequestHeader("Authorization") String authorizationHeader
    ) {
        String token = authorizationHeader.substring(7);
        String userId = jwtUtil.getUserIdFromToken(token);

        cancelJoinClassroomUseCase.cancel(classroomId, userId);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/waiting")
    public ResponseEntity<ApiResponse<WaitingListResponse>> getWaitingList(
            @PathVariable Long classroomId
    ) {
        WaitingListResponse response = getWaitingListUseCase.getWaitingList(classroomId);

        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @PatchMapping("/accept")
    public ResponseEntity<Void> acceptMember(
            @PathVariable Long classroomId,
            @RequestBody @Valid MemberRequest memberRequest
    ) {
        acceptMemberUseCase.accept(classroomId, memberRequest.userId());

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/disagree")
    public ResponseEntity<Void> disagreeMember(
            @PathVariable Long classroomId,
            @RequestBody @Valid MemberRequest memberRequest
    ) {
        disagreeMemberUseCase.disagree(classroomId, memberRequest.userId());

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/members")
    public ResponseEntity<Void> kickMember(
            @PathVariable Long classroomId,
            @RequestBody @Valid MemberRequest memberRequest
    ) {
        kickMemberUseCase.kick(classroomId, memberRequest.userId());

        return ResponseEntity.noContent().build();
    }
}
