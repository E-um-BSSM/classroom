package eum.classroom.domain.classroom.application.usecase;

import eum.classroom.domain.classroom.application.exception.ClassroomNotFoundException;
import eum.classroom.domain.classroom.application.repository.ClassroomRepository;
import eum.classroom.domain.classroom.entity.Classroom;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;

@Service
@RequiredArgsConstructor
public class CreateClassroomCodeUseCase {

    private final ClassroomRepository classroomRepository;

    private static final String alpha = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final SecureRandom random = new SecureRandom();

    public static String classroomCodeGenerator() {
        StringBuilder sb = new StringBuilder(8);
        for (int i = 0; i < 8; i++) {
            sb.append(alpha.charAt(random.nextInt(alpha.length())));
        }
        return sb.toString();
    }

    @Transactional
    public void createClassroomCode(Long classroomId) {
        Classroom classroom = classroomRepository.findById(classroomId)
                .orElseThrow(ClassroomNotFoundException::new);

        String newCode;
        do {
            newCode = classroomCodeGenerator();
        } while (classroomRepository.existsByClassroomCode(newCode));

        classroom.updateClassroomCode(newCode);
    }
}