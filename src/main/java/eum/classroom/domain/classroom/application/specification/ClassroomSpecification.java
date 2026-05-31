package eum.classroom.domain.classroom.application.specification;

import eum.classroom.domain.classroom.application.dto.request.ClassroomSearchRequest;
import eum.classroom.domain.classroom.entity.Classroom;
import eum.classroom.domain.classroom.entity.ClassroomTag;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

public class ClassroomSpecification {
    public static Specification<Classroom> searchWith(ClassroomSearchRequest request) {
        return (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (request.difficulty() != null) {
                predicates.add(builder.equal(root.get("difficulty"), request.difficulty()));
            }

            if (request.status() != null) {
                predicates.add(builder.equal(root.get("status"), request.status()));
            }

            if (!CollectionUtils.isEmpty(request.tags())) {
                Join<Classroom, ClassroomTag> join = root.join("tags", JoinType.INNER);
                predicates.add(join.get("content").in(request.tags()));
                query.distinct(true);
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
