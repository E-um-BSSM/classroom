package eum.classroom.domain.assignment.application.repository;

import eum.classroom.domain.classroom.entity.Classroom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface AssignmentRepository extends JpaRepository<Classroom, Long>, JpaSpecificationExecutor<Classroom> {
}
