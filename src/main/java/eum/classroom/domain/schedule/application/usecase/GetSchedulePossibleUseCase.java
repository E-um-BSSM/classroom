package eum.classroom.domain.schedule.application.usecase;

import eum.classroom.domain.schedule.application.dto.request.ScheduleCheckRequest;
import eum.classroom.domain.schedule.application.dto.response.ScheduleCheckResponse;
import eum.classroom.domain.schedule.application.exception.ScheduleUserNotFoundException;
import eum.classroom.domain.schedule.application.repository.ScheduleRepository;
import eum.classroom.domain.schedule.application.repository.ScheduleUserRepository;
import eum.classroom.domain.schedule.entity.ScheduleUser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GetSchedulePossibleUseCase {

    private final ScheduleRepository scheduleRepository;
    private final ScheduleUserRepository scheduleUserRepository;

    @Transactional(readOnly = true)
    public ScheduleCheckResponse check(ScheduleCheckRequest request) {
        ScheduleUser scheduleUser = scheduleUserRepository.findById(request.toEntity())
                .orElseThrow(ScheduleUserNotFoundException::new);

        return ScheduleCheckResponse.from(scheduleUser);
    }
}
