package eum.classroom.domain.past.application.repository;

import eum.classroom.domain.past.entity.Schedule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    Page<Schedule> findByClassId(Long classId, Pageable pageable);
}
