package eum.classroom.domain.classroom.application.repository;

import eum.classroom.domain.classroom.entity.Classroom;
import eum.classroom.domain.classroom.entity.ClassroomTag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ClassroomTagRepository extends JpaRepository<ClassroomTag, Long>, JpaSpecificationExecutor<ClassroomTag> {
    void deleteByClassroom(Classroom classroom);
}
