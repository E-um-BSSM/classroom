package eum.classroom.domain.schedule.adapter.controller;

import eum.classroom.domain.schedule.application.dto.request.ScheduleCheckRequest;
import eum.classroom.domain.schedule.application.dto.request.ScheduleRequest;
import eum.classroom.domain.schedule.application.dto.response.ScheduleCheckResponse;
import eum.classroom.domain.schedule.application.dto.response.ScheduleCreateResponse;
import eum.classroom.domain.schedule.application.dto.response.ScheduleListResponse;
import eum.classroom.domain.schedule.application.usecase.*;
import eum.classroom.domain.schedule.application.dto.response.ScheduleResponse;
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
@RequestMapping("/classes/{classroomId}/schedules")
@RequiredArgsConstructor
public class ScheduleController {

    private final CreateScheduleUseCase createScheduleUseCase;
    private final UpdateScheduleUseCase updateScheduleUseCase;
    private final DeleteScheduleUseCase deleteScheduleUseCase;
    private final GetScheduleUseCase getScheduleUseCase;
    private final GetScheduleListUseCase getScheduleListUseCase;
    private final GetSchedulePossibleUseCase getSchedulePossibleUseCase;

    /**
     * Create
     *
     * @param classroomId
     * @param scheduleRequest
     * @return
     */
    @PostMapping
    @RequireClassroomRole(ClassroomRole.MENTOR)
    public ResponseEntity<ApiResponse<ScheduleCreateResponse>> createSchedule(
            @PathVariable Long classroomId,
            @RequestBody @Valid ScheduleRequest scheduleRequest
            ) {
        ScheduleCreateResponse response = createScheduleUseCase.create(scheduleRequest, classroomId);

        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(response));
    }

    /**
     * Get Single
     * @param classroomId
     * @param scheduleId
     * @return
     */
    @GetMapping("/{scheduleId}")
    public ResponseEntity<ApiResponse<ScheduleResponse>> getSchedule(
            @PathVariable Long classroomId,
            @PathVariable Long scheduleId
    ) {
        ScheduleResponse response = getScheduleUseCase.get(classroomId, scheduleId);

        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    /**
     * Get List
     * @param classroomId
     * @return
     */
    @GetMapping
    public ResponseEntity<ApiResponse<ScheduleListResponse>> getScheduleList(
            @PathVariable Long classroomId
    ) {
        ScheduleListResponse response = getScheduleListUseCase.getList(classroomId);

        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    /**
     * Update
     * @param classroomId
     * @param scheduleId
     * @param scheduleRequest
     * @return
     */
    @PatchMapping("/{scheduleId}")
    @RequireClassroomRole(ClassroomRole.MENTOR)
    public ResponseEntity<Void> updateSchedule(
            @PathVariable Long classroomId,
            @PathVariable Long scheduleId,
            @RequestBody @Valid ScheduleRequest scheduleRequest
    ) {
        updateScheduleUseCase.update(scheduleRequest, classroomId, scheduleId);

        return ResponseEntity.noContent().build();
    }

    /**
     * Delete
     * @param classroomId
     * @param scheduleId
     * @return
     */
    @DeleteMapping("/{scheduleId}")
    @RequireClassroomRole(ClassroomRole.MENTOR)
    public ResponseEntity<Void> deleteSchedule(
            @PathVariable Long classroomId,
            @PathVariable Long scheduleId
    ) {
        deleteScheduleUseCase.delete(classroomId, scheduleId);

        return ResponseEntity.noContent().build();
    }

    /**
     * 사용자가 이 스케줄이 가능한지 아닌지 판단
     * @param classroomId
     * @param scheduleId
     * @return
     */
    @GetMapping("/{scheduleId}/check")
    public ResponseEntity<ApiResponse<ScheduleCheckResponse>> getScheduleUserCheck(
            @PathVariable Long classroomId,
            @PathVariable Long scheduleId
    ) {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal(); // Extract userId

        ScheduleCheckRequest request = new ScheduleCheckRequest(scheduleId, userId);
        ScheduleCheckResponse response = getSchedulePossibleUseCase.check(request);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }
}
