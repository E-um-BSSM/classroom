package eum.classroom.domain.past.application.repository;

import eum.classroom.domain.past.entity.ScheduleUser;
import eum.classroom.domain.past.entity.ScheduleUserId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScheduleUserRepository extends JpaRepository<ScheduleUser, ScheduleUserId> {
}
