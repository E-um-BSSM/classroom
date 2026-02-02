package eum.classroom.domain.past.application.repository;

import eum.classroom.domain.past.entity.ClassMember;
import eum.classroom.domain.past.entity.ClassMemberId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClassMemberRepository extends JpaRepository<ClassMember, ClassMemberId> {
    java.util.List<ClassMember> findByIdClassId(Long classId);
}
