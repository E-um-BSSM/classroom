package eum.classroom.domain.service;

import eum.classroom.domain.dto.request.ClassRequest;
import eum.classroom.domain.dto.response.ClassResponse;
import eum.classroom.domain.entity.ClassMemberId;
import eum.classroom.domain.entity.ClassRoom;
import eum.classroom.domain.entity.ClassTag;
import eum.classroom.domain.repository.ClassMemberRepository;
import eum.classroom.domain.repository.ClassTagRepository;
import eum.classroom.global.constclass.ClassRole;
import eum.classroom.global.constclass.ClassStatus;
import eum.classroom.global.exception.BadRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class ClassDomainService {

    private final ClassTagRepository classTagRepository;
    private final ClassMemberRepository classMemberRepository;
    private final Random random = new Random();

    public ClassRoom createClass(ClassRequest request, String creatorId) {
        return ClassRoom.builder()
                .title(request.title())
                .description(request.description())
                .difficultyLevel(defaultDifficulty(request))
                .classRoomCode(generateCode())
                .createdBy(creatorId)
                .classStatus(defaultStatus(request))
                .build();
    }

    public void replaceTags(ClassRoom classRoom, List<String> tags) {
        classTagRepository.deleteByClassId(classRoom.getId());
        saveTags(classRoom, tags);
    }

    private Long generateCode() {
        return Math.abs(random.nextLong());
    }

    private Long defaultDifficulty(ClassRequest request) {
        return request.difficulty() == null ? 0L : request.difficulty();
    }

    private ClassStatus defaultStatus(ClassRequest request) {
        return request.status() == null ? ClassStatus.ACTIVE : request.status();
    }

    public void saveTags(ClassRoom classRoom, List<String> tags) {
        if (tags == null) {
            return;
        }
        tags.forEach(tag -> classTagRepository.save(
                ClassTag.builder().classRoom(classRoom).classId(classRoom.getId()).content(tag).build()
        ));
    }

    public void assertMentor(ClassRoom classRoom, String actorId) {
        if (classRoom.getCreatedBy().equals(actorId)) {
            return;
        }
        classMemberRepository.findById(new ClassMemberId(classRoom.getId(), actorId))
                .filter(member -> member.getRole() == ClassRole.MENTOR)
                .orElseThrow(() -> new BadRequestException("Only mentor can perform this action"));
    }
}
