package eum.classroom.domain.controller;

import eum.classroom.domain.dto.request.ClassRequest;
import eum.classroom.domain.dto.request.ClassSearchRequest;
import eum.classroom.domain.dto.response.ClassResponse;
import eum.classroom.domain.service.ClassService;
import eum.classroom.global.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/classes")
@RequiredArgsConstructor
public class ClassController {

    private final ClassService classService;

    @PostMapping
    public ResponseEntity<ApiResponse<ClassResponse>> createClass(
            Authentication auth, @RequestBody ClassRequest request
    ) {
        return ResponseEntity.ok(ApiResponse.ok(classService.create(request, auth.getName())));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<ClassResponse>>> getClassList(
            @ModelAttribute ClassSearchRequest request, Pageable pageable
    ) {
        return ResponseEntity.ok(ApiResponse.ok(classService.search(request, pageable)));
    }

    @GetMapping("/{classId}")
    public ResponseEntity<ApiResponse<ClassResponse>> getClass(
            @PathVariable Long classId
    ) {
        return ResponseEntity.ok(ApiResponse.ok(classService.get(classId)));
    }

    @PatchMapping("/{classId}")
    public ResponseEntity<ApiResponse<ClassResponse>> updateClass(
            Authentication auth, @PathVariable Long classId, @RequestBody ClassRequest request
    ) {
        return ResponseEntity.ok(ApiResponse.ok(classService.update(classId, request, auth.getName())));
    }

    @DeleteMapping("/{classId}")
    public ResponseEntity<ApiResponse<Void>> deleteClass(
            Authentication auth, @PathVariable Long classId
    ) {
        classService.delete(classId, auth.getName());
        return ResponseEntity.ok(ApiResponse.ok(null));
    }
}
