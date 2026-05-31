package eum.classroom.domain.classroom.application.usecase;

import eum.classroom.domain.classroom.application.dto.request.ClassroomCreateRequest;
import eum.classroom.domain.classroom.application.dto.response.ClassroomCreateResponse;
import eum.classroom.domain.classroom.application.repository.ClassroomRepository;
import eum.classroom.domain.classroom.application.repository.ClassroomTagRepository;
import eum.classroom.domain.classroom.entity.Classroom;
import eum.classroom.domain.classroom.entity.ClassroomTag;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CreateClassroomUseCase {

    private final ClassroomRepository classroomRepository;
    private final ClassroomTagRepository classroomTagRepository;

    @Transactional
    public ClassroomCreateResponse create(ClassroomCreateRequest request, String createdBy) {
        Classroom classroom = request.toEntity(createdBy);
        Classroom savedClassroom = classroomRepository.save(classroom);
        List<String> tagContents = request.tags();

        if (tagContents != null && !tagContents.isEmpty()) {
            List<ClassroomTag> tagsToSave = tagContents.stream().map(tagContent -> ClassroomTag.builder()
                    .content(tagContent)
                    .classroom(savedClassroom)
                    .build())
                    .toList();
            classroomTagRepository.saveAll(tagsToSave);
        }

        return ClassroomCreateResponse.from(savedClassroom);
    }
}
