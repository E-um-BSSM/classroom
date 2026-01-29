package eum.classroom.domain.controller;

import eum.classroom.domain.dto.request.ClassScheduleRequest;
import eum.classroom.domain.dto.response.ClassScheduleResponse;
import eum.classroom.domain.service.ScheduleService;
import eum.classroom.global.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/classes")
@RequiredArgsConstructor
public class ClassScheduleController {

    private final ScheduleService scheduleService;

    @GetMapping("/{classId}/schedules")
    public ResponseEntity<ApiResponse<Page<ClassScheduleResponse>>> schedules(
            @PathVariable Long classId, Pageable pageable
    ) {
        return ResponseEntity.ok(ApiResponse.ok(scheduleService.list(classId, pageable)));
    }

    @PostMapping("/{classId}/schedules")
    public ResponseEntity<ApiResponse<ClassScheduleResponse>> createSchedule(
            @PathVariable Long classId, @RequestBody ClassScheduleRequest request
    ) {
        return ResponseEntity.ok(ApiResponse.ok(scheduleService.create(classId, request)));
    }

    @GetMapping("/{classId}/schedules/{scheduleId}")
    public ResponseEntity<ApiResponse<ClassScheduleResponse>> getSchedule(
            @PathVariable Long classId, @PathVariable Long scheduleId
    ) {
        return ResponseEntity.ok(ApiResponse.ok(scheduleService.get(classId, scheduleId)));
    }

    @PutMapping("/{classId}/schedules/{schedulesId}")
    public ResponseEntity<ApiResponse<ClassScheduleResponse>> updateSchedule(
            @PathVariable Long classId, @PathVariable Long schedulesId, @RequestBody ClassScheduleRequest request
    ) {
        return ResponseEntity.ok(ApiResponse.ok(scheduleService.update(classId, schedulesId, request)));
    }

    @DeleteMapping("/{classId}/schedules/{schedulesId}")
    public ResponseEntity<ApiResponse<Void>> deleteSchedule(
            @PathVariable Long classId, @PathVariable Long schedulesId
    ) {
        scheduleService.delete(classId, schedulesId);
        return ResponseEntity.ok(ApiResponse.ok(null));
    }
}
