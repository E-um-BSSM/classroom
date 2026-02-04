package eum.classroom.domain.member.application.repository;

import eum.classroom.domain.member.entity.ClassroomMember;
import eum.classroom.domain.member.entity.ClassroomMemberId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ClassroomMemberRepository extends JpaRepository<ClassroomMember, ClassroomMemberId>, JpaSpecificationExecutor<ClassroomMember> {
}
