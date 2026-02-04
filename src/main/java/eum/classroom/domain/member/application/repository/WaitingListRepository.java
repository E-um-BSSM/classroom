package eum.classroom.domain.member.application.repository;

import eum.classroom.domain.member.entity.WaitingList;
import eum.classroom.domain.member.entity.WaitingListId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface WaitingListRepository extends JpaRepository<WaitingList, WaitingListId>, JpaSpecificationExecutor<WaitingList> {
}
