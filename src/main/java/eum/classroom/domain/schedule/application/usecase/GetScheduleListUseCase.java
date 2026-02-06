package eum.classroom.domain.schedule.application.usecase;

import eum.classroom.domain.schedule.application.dto.response.ScheduleListResponse;
import eum.classroom.domain.schedule.application.dto.response.ScheduleResponse;
import eum.classroom.domain.schedule.application.repository.ScheduleRepository;
import eum.classroom.domain.schedule.entity.Schedule;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetScheduleListUseCase {

    private final ScheduleRepository scheduleRepository;

    @Transactional(readOnly = true)
    public ScheduleListResponse getList(Long classroomId) {
        List<Schedule> schedules = scheduleRepository.findAllByClassroomId(classroomId);
        List<ScheduleResponse> scheduleList = schedules.stream().map(ScheduleResponse::from).toList();
        ScheduleListResponse scheduleListResponse = new ScheduleListResponse(scheduleList);

        return scheduleListResponse;
    }
}
