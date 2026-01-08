package eum.classroom.domain.repository;

import eum.classroom.domain.dto.response.ClassResponse;
import eum.classroom.domain.entity.ClassRoom;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClassRoomRepository extends JpaRepository<ClassRoom, Long> {
}
