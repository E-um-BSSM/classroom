package eum.classroom.domain.schedule.application.usecase;

import eum.classroom.domain.schedule.application.dto.request.ScheduleRequest;
import eum.classroom.domain.schedule.application.dto.request.ScheduleTime;
import eum.classroom.domain.schedule.application.exception.ScheduleNotFoundException;
import eum.classroom.domain.schedule.application.repository.ScheduleRepository;
import eum.classroom.domain.schedule.entity.Schedule;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateScheduleUseCase {

    private final ScheduleRepository scheduleRepository;

    @Transactional
    public void update(ScheduleRequest request, Long classroomId, Long scheduleId) {
        Schedule schedule = scheduleRepository.findById(scheduleId)
                .orElseThrow(ScheduleNotFoundException::new);

        ScheduleTime time = ScheduleTime.from(request);

        schedule.update(
                request.title(),
                request.description(),
                request.status(),
                time.start(),
                time.end(),
                request.location()
        );
    }
}
