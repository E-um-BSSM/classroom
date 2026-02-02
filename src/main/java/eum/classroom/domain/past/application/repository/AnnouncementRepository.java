package eum.classroom.domain.past.application.repository;

import eum.classroom.domain.past.entity.Announcement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnnouncementRepository extends JpaRepository<Announcement, Long> {
    List<Announcement> findByClassId(Long classId);
}
