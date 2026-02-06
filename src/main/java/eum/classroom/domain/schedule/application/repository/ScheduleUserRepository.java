package eum.classroom.domain.schedule.application.repository;

import eum.classroom.domain.schedule.entity.ScheduleUser;
import eum.classroom.domain.schedule.entity.ScheduleUserId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ScheduleUserRepository extends JpaRepository<ScheduleUser, ScheduleUserId> {
}
