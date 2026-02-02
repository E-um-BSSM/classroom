package eum.classroom.domain.past.application.repository;

import eum.classroom.domain.past.entity.WaitingList;
import eum.classroom.domain.past.entity.WaitingListId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WaitingListRepository extends JpaRepository<WaitingList, WaitingListId> {
    java.util.List<WaitingList> findByIdClassId(Long classId);
}
