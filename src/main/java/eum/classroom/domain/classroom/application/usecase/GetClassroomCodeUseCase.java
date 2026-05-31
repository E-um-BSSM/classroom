package eum.classroom.domain.classroom.application.usecase;

import eum.classroom.domain.classroom.application.dto.response.ClassroomCodeResponse;
import eum.classroom.domain.classroom.application.exception.ClassroomNotFoundException;
import eum.classroom.domain.classroom.application.repository.ClassroomRepository;
import eum.classroom.domain.classroom.entity.Classroom;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetClassroomCodeUseCase {

    private final ClassroomRepository classroomRepository;

    @Transactional(readOnly = true)
    public ClassroomCodeResponse getClassroomCode(Long classroomId) {
        Classroom classroom = classroomRepository.findById(classroomId)
                .orElseThrow(ClassroomNotFoundException::new);

        String classroomCode = classroom.getClassroomCode();
        if (classroomCode != null && !classroomCode.isEmpty()) {
            return ClassroomCodeResponse.from(classroomCode);
        }
        return null;
    }
}
