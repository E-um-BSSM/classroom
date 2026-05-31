package eum.classroom.domain.member.adapter.controller;

import eum.classroom.domain.member.application.dto.request.MemberRequest;
import eum.classroom.domain.member.application.dto.response.ClassroomJoinResponse;
import eum.classroom.domain.member.application.dto.response.WaitingListResponse;
import eum.classroom.domain.member.application.usecase.*;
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
@RequestMapping("classes/{classroomId}")
@RequiredArgsConstructor
public class MemberController {

    private final AcceptMemberUseCase acceptMemberUseCase;
    private final CancelJoinClassroomUseCase cancelJoinClassroomUseCase;
    private final DisagreeMemberUseCase disagreeMemberUseCase;
    private final GetWaitingListUseCase getWaitingListUseCase;
    private final JoinClassroomUseCase joinClassroomUseCase;
    private final KickMemberUseCase kickMemberUseCase;

    @PostMapping("/join")
    public ResponseEntity<ApiResponse<ClassroomJoinResponse>> joinClassroom(
            @PathVariable Long classroomId
    ) {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        ClassroomJoinResponse response = joinClassroomUseCase.join(classroomId, userId);

        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(response));
    }

    @DeleteMapping("/join")
    public ResponseEntity<Void> cancelJoinClassroom(
            @PathVariable Long classroomId
    ) {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        cancelJoinClassroomUseCase.cancel(classroomId, userId);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/waiting")
    @RequireClassroomRole(ClassroomRole.MENTOR)
    public ResponseEntity<ApiResponse<WaitingListResponse>> getWaitingList(
            @PathVariable Long classroomId
    ) {
        WaitingListResponse response = getWaitingListUseCase.getWaitingList(classroomId);

        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @PatchMapping("/accept")
    @RequireClassroomRole(ClassroomRole.MENTOR)
    public ResponseEntity<Void> acceptMember(
            @PathVariable Long classroomId,
            @RequestBody @Valid MemberRequest memberRequest
    ) {
        acceptMemberUseCase.accept(classroomId, memberRequest.userId());

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/disagree")
    @RequireClassroomRole(ClassroomRole.MENTOR)
    public ResponseEntity<Void> disagreeMember(
            @PathVariable Long classroomId,
            @RequestBody @Valid MemberRequest memberRequest
    ) {
        disagreeMemberUseCase.disagree(classroomId, memberRequest.userId());

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/members")
    @RequireClassroomRole(ClassroomRole.MENTOR)
    public ResponseEntity<Void> kickMember(
            @PathVariable Long classroomId,
            @RequestBody @Valid MemberRequest memberRequest
    ) {
        kickMemberUseCase.kick(classroomId, memberRequest.userId());

        return ResponseEntity.noContent().build();
    }
}
