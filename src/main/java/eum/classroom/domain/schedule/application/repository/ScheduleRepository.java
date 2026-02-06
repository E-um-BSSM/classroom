package eum.classroom.domain.schedule.application.repository;

import eum.classroom.domain.schedule.entity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    Optional<Schedule> findByIdAndClassroomId(Long id, Long classroomId);

    List<Schedule> findAllByClassroomId(Long classroomId);
}
