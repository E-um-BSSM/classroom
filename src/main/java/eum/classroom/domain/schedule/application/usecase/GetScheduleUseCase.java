package eum.classroom.domain.schedule.application.usecase;

import eum.classroom.domain.schedule.application.dto.response.ScheduleResponse;
import eum.classroom.domain.schedule.application.exception.ScheduleNotFoundException;
import eum.classroom.domain.schedule.application.repository.ScheduleRepository;
import eum.classroom.domain.schedule.entity.Schedule;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetScheduleUseCase {

    private final ScheduleRepository scheduleRepository;

    @Transactional(readOnly = true)
    public ScheduleResponse get(Long classroomId, Long scheduleId) {
        Schedule schedule = scheduleRepository.findByIdAndClassroomId(scheduleId, classroomId)
                .orElseThrow(ScheduleNotFoundException::new);
        return ScheduleResponse.from(schedule);
    }
}
