package eum.classroom.domain.controller;

import eum.classroom.domain.dto.response.MemberAcceptResponse;
import eum.classroom.domain.service.MemberService;
import eum.classroom.global.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/classes")
@RequiredArgsConstructor
public class ClassMemberController {

    private final MemberService memberService;

    @PostMapping("/{classId}/invite")
    public ResponseEntity<ApiResponse<Long>> createInviteCode(
            Authentication auth, @PathVariable Long classId
    ) {
        Long code = memberService.createInviteCode(classId, auth.getName());
        return ResponseEntity.ok(ApiResponse.ok(code));
    }

    @GetMapping("/{classId}/invite")
    public ResponseEntity<ApiResponse<Long>> getInviteCode(
            Authentication auth, @PathVariable Long classId
    ) {
        Long code = memberService.getInviteCode(classId, auth.getName());
        return ResponseEntity.ok(ApiResponse.ok(code));
    }

    @PostMapping("/{classId}/join")
    public ResponseEntity<ApiResponse<Void>> joinClass(
            Authentication auth, @PathVariable Long classId
    ) {
        memberService.join(classId, auth.getName());
        return ResponseEntity.ok(ApiResponse.ok(null));
    }

    @DeleteMapping("/{classId}/join")
    public ResponseEntity<ApiResponse<Void>> cancelJoin(
            Authentication auth, @PathVariable Long classId
    ) {
        memberService.cancelJoin(classId, auth.getName());
        return ResponseEntity.ok(ApiResponse.ok(null));
    }

    @PatchMapping("/{classId}/accept")
    public ResponseEntity<ApiResponse<MemberAcceptResponse>> acceptMember(
            Authentication auth, @PathVariable Long classId, @RequestParam("userId") String userId
    ) {
        return ResponseEntity.ok(ApiResponse.ok(memberService.accept(classId, userId, auth.getName())));
    }

    @DeleteMapping("/{classId}/disagree")
    public ResponseEntity<ApiResponse<Void>> disagreeMember(
            Authentication auth, @PathVariable Long classId, @RequestParam("userId") String userId
    ) {
        memberService.disagree(classId, userId, auth.getName());
        return ResponseEntity.ok(ApiResponse.ok(null));
    }

    @DeleteMapping("/{classId}/members")
    public ResponseEntity<ApiResponse<Void>> kickMember(
            Authentication auth, @PathVariable Long classId, @RequestParam("userId") String userId
    ) {
        memberService.kick(classId, userId, auth.getName());
        return ResponseEntity.ok(ApiResponse.ok(null));
    }
}
