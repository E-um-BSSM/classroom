package eum.classroom.domain.classroom.application.usecase;

import eum.classroom.domain.classroom.application.dto.request.ClassroomSearchRequest;
import eum.classroom.domain.classroom.application.dto.response.ClassroomListResponse;
import eum.classroom.domain.classroom.application.dto.response.ClassroomSearchResponse;
import eum.classroom.domain.classroom.application.repository.ClassroomRepository;
import eum.classroom.domain.classroom.application.specification.ClassroomSpecification;
import eum.classroom.domain.classroom.entity.Classroom;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetClassroomListUseCase {

    private final ClassroomRepository classroomRepository;

    @Transactional(readOnly = true)
    public ClassroomListResponse getList(ClassroomSearchRequest request, String currentUserId) {
        Specification<Classroom> spec = ClassroomSpecification.searchWith(request, currentUserId);

        List<Classroom> classrooms = classroomRepository.findAll(spec);

        List<ClassroomSearchResponse> classroomList = classrooms.stream().map(ClassroomSearchResponse::from).toList();

        ClassroomListResponse classroomListResponse = new ClassroomListResponse(classroomList);
        return classroomListResponse;
    }
}
