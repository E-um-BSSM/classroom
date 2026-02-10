package eum.classroom.domain.classroom.application.usecase;

import eum.classroom.domain.classroom.application.dto.response.ClassroomSearchResponse;
import eum.classroom.domain.classroom.application.exception.ClassroomNotFoundException;
import eum.classroom.domain.classroom.application.repository.ClassroomRepository;
import eum.classroom.domain.classroom.application.repository.ClassroomTagRepository;
import eum.classroom.domain.classroom.entity.Classroom;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetClassroomUseCase {

    private final ClassroomRepository classroomRepository;
    private final ClassroomTagRepository classroomTagRepository;

    @Transactional(readOnly = true)
    public ClassroomSearchResponse get(Long classroomId) {
        Classroom classroom = classroomRepository.findById(classroomId)
                .orElseThrow(ClassroomNotFoundException::new);

        return ClassroomSearchResponse.from(classroom);
    }
}
