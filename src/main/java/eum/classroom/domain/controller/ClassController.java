package eum.classroom.domain.controller;

import eum.classroom.domain.dto.request.ClassRequest;
import eum.classroom.domain.dto.request.ClassSearchRequest;
import eum.classroom.domain.dto.response.ClassResponse;
import eum.classroom.domain.service.ClassReadService;
import eum.classroom.domain.service.ClassWriteService;
import eum.classroom.global.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/classes")
@RequiredArgsConstructor
public class ClassController {

    private final ClassReadService classReadService;
    private final ClassWriteService classWriteService;

    @PostMapping
    public ResponseEntity<ApiResponse<ClassResponse>> createClass(
            @RequestBody ClassRequest request
    ) {
        return ResponseEntity.ok(ApiResponse.ok(classWriteService.create(request)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<ClassResponse>>> getClassList(
            @ModelAttribute ClassSearchRequest request, Pageable pageable
    ) {
        return ResponseEntity.ok(ApiResponse.ok(classReadService.getClassList(request, pageable)));
    }

    @GetMapping("/{classId}")
    public ResponseEntity<ApiResponse<ClassResponse>> getClass(
            @PathVariable Long classId
    ) {
        return ResponseEntity.ok(ApiResponse.ok(classReadService.getClass(classId)));
    }

    @PatchMapping("/{classId}")
    public ResponseEntity<ApiResponse<ClassResponse>> updateClass(
            @PathVariable Long classId, @RequestBody ClassRequest request
    ) {
        return ResponseEntity.ok(ApiResponse.ok(classWriteService.update(classId, request)));
    }

    @DeleteMapping("/{classId}")
    public ResponseEntity<ApiResponse<Void>> deleteClass(
            @PathVariable Long classId
    ) {
        classWriteService.delete(classId);
        return ResponseEntity.ok(ApiResponse.ok(null));
    }
}
