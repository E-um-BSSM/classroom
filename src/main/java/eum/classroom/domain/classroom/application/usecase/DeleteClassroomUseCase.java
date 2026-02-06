package eum.classroom.domain.classroom.application.usecase;

import eum.classroom.domain.classroom.application.exception.ClassroomNotFoundException;
import eum.classroom.domain.classroom.application.repository.ClassroomRepository;
import eum.classroom.domain.classroom.application.repository.ClassroomTagRepository;
import eum.classroom.domain.classroom.entity.Classroom;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeleteClassroomUseCase {

    private final ClassroomRepository classroomRepository;
    private final ClassroomTagRepository classroomTagRepository;

    @Transactional
    public void delete(Long classroomId) {
        Classroom classroom = classroomRepository.findById(classroomId)
                .orElseThrow(ClassroomNotFoundException::new);

        classroomRepository.deleteById(classroomId);
        classroomTagRepository.deleteByClassroom(classroom);
    }
}
