package eum.classroom.domain.classroom.application.specification;

import eum.classroom.domain.classroom.application.dto.request.ClassroomSearchRequest;
import eum.classroom.domain.classroom.entity.Classroom;
import eum.classroom.domain.classroom.entity.ClassroomTag;
import eum.classroom.domain.member.entity.ClassroomMember;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

public class ClassroomSpecification {
    public static Specification<Classroom> searchWith(ClassroomSearchRequest request, String currentUserId) {
        return (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (request.difficulty() != null) {
                predicates.add(builder.equal(root.get("difficulty"), request.difficulty()));
            }

            if (request.status() != null) {
                predicates.add(builder.equal(root.get("classroomStatus"), request.status()));
            }

            if (!CollectionUtils.isEmpty(request.tags())) {
                Join<Classroom, ClassroomTag> join = root.join("classroomTags", JoinType.INNER);
                predicates.add(join.get("content").in(request.tags()));
                query.distinct(true);
            }

            if (Boolean.TRUE.equals(request.isMyClasses()) && currentUserId != null) {
                Join<Classroom, ClassroomMember> join = root.join("classroomMembers", JoinType.INNER);
                predicates.add(builder.equal(join.get("id").get("userId"), currentUserId));
                query.distinct(true);
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
