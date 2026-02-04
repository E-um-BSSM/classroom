package eum.classroom.domain.schedule.application.usecase;

import eum.classroom.domain.schedule.application.exception.ScheduleNotFoundException;
import eum.classroom.domain.schedule.application.repository.ScheduleRepository;
import eum.classroom.domain.schedule.entity.Schedule;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeleteScheduleUseCase {

    private final ScheduleRepository scheduleRepository;

    @Transactional
    public void delete(Long classroomId, Long scheduleId) {
        Schedule schedule = scheduleRepository.findByIdAndClassroomId(scheduleId, classroomId)
                .orElseThrow(ScheduleNotFoundException::new);

        scheduleRepository.deleteById(scheduleId);
    }
}
