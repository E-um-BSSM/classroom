package eum.classroom.domain.controller;

import eum.classroom.domain.dto.response.MemberAcceptResponse;
import eum.classroom.domain.service.MemberService;
import eum.classroom.global.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/classes")
@RequiredArgsConstructor
public class ClassMemberController {

    private final MemberService memberService;

    @PostMapping("/{classId}/invite")
    public ResponseEntity<ApiResponse<Long>> createInviteCode(
            @PathVariable Long classId
    ) {
        Long code = memberService.createInviteCode(classId);
        return ResponseEntity.ok(ApiResponse.ok(code));
    }

    @GetMapping("/{classId}/invite")
    public ResponseEntity<ApiResponse<Long>> getInviteCode(
            @PathVariable Long classId
    ) {
        Long code = memberService.getInviteCode(classId);
        return ResponseEntity.ok(ApiResponse.ok(code));
    }

    @PostMapping("/{classId}/join")
    public ResponseEntity<ApiResponse<Void>> joinClass(
            @PathVariable Long classId
    ) {
        memberService.join(classId);
        return ResponseEntity.ok(ApiResponse.ok(null));
    }

    @DeleteMapping("/{classId}/join")
    public ResponseEntity<ApiResponse<Void>> cancelJoin(
            @PathVariable Long classId
    ) {
        memberService.cancelJoin(classId);
        return ResponseEntity.ok(ApiResponse.ok(null));
    }

    @PatchMapping("/{classId}/accept")
    public ResponseEntity<ApiResponse<MemberAcceptResponse>> acceptMember(
            @PathVariable Long classId, @RequestParam("userId") String userId
    ) {
        return ResponseEntity.ok(ApiResponse.ok(memberService.accept(classId, userId)));
    }

    @DeleteMapping("/{classId}/disagree")
    public ResponseEntity<ApiResponse<Void>> disagreeMember(
            @PathVariable Long classId, @RequestParam("userId") String userId
    ) {
        memberService.disagree(classId, userId);
        return ResponseEntity.ok(ApiResponse.ok(null));
    }

    @DeleteMapping("/{classId}/members")
    public ResponseEntity<ApiResponse<Void>> kickMember(
            @PathVariable Long classId, @RequestParam("userId") String userId
    ) {
        memberService.kick(classId, userId);
        return ResponseEntity.ok(ApiResponse.ok(null));
    }
}
