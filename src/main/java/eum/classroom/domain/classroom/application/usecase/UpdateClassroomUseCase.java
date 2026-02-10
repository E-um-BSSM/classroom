package eum.classroom.domain.classroom.application.usecase;

import eum.classroom.domain.classroom.application.dto.request.ClassroomCreateRequest;
import eum.classroom.domain.classroom.application.exception.ClassroomNotFoundException;
import eum.classroom.domain.classroom.application.repository.ClassroomRepository;
import eum.classroom.domain.classroom.entity.Classroom;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateClassroomUseCase {

    private final ClassroomRepository classroomRepository;

    @Transactional
    public void update(ClassroomCreateRequest request, Long classroomId) {
        Classroom classroom = classroomRepository.findById(classroomId)
                .orElseThrow(ClassroomNotFoundException::new);

        classroom.update(
                request.title(),
                request.description(),
                request.difficulty(),
                request.accessScope(),
                request.status()
        );
    }
}
