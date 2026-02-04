package eum.classroom.domain.schedule.application.usecase;

import eum.classroom.domain.schedule.application.dto.request.ScheduleRequest;
import eum.classroom.domain.schedule.application.dto.response.ScheduleCreateResponse;
import eum.classroom.domain.schedule.application.repository.ScheduleRepository;
import eum.classroom.domain.schedule.entity.Schedule;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateScheduleUseCase {

    private final ScheduleRepository scheduleRepository;

    @Transactional
    public ScheduleCreateResponse create(ScheduleRequest request, Long classroomId) {
        Schedule schedule = request.toEntity(classroomId);
        scheduleRepository.save(schedule);
        return ScheduleCreateResponse.from(schedule);
    }
}
