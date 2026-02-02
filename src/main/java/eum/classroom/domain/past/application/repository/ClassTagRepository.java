package eum.classroom.domain.past.application.repository;

import eum.classroom.domain.past.entity.ClassTag;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClassTagRepository extends JpaRepository<ClassTag, Long> {
    java.util.List<ClassTag> findByClassId(Long classId);

    void deleteByClassId(Long classId);
}
