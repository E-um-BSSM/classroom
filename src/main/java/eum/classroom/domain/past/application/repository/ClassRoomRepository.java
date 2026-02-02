package eum.classroom.domain.past.application.repository;

import eum.classroom.domain.dto.response.ClassResponse;
import eum.classroom.domain.past.entity.ClassRoom;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClassRoomRepository extends JpaRepository<ClassRoom, Long> {
}
