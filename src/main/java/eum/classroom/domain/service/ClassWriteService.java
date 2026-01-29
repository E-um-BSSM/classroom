package eum.classroom.domain.service;

import eum.classroom.domain.dto.request.ClassRequest;
import eum.classroom.domain.dto.response.ClassResponse;
import eum.classroom.domain.entity.ClassMemberId;
import eum.classroom.domain.entity.ClassRoom;
import eum.classroom.domain.entity.ClassTag;
import eum.classroom.domain.repository.ClassMemberRepository;
import eum.classroom.domain.repository.ClassRoomRepository;
import eum.classroom.domain.repository.ClassTagRepository;
import eum.classroom.global.config.SecurityUtil;
import eum.classroom.global.constclass.ClassRole;
import eum.classroom.global.constclass.ClassStatus;
import eum.classroom.global.exception.BadRequestException;
import eum.classroom.global.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class ClassWriteService {

    private final ClassRoomRepository classRoomRepository;
    private final ClassTagRepository classTagRepository;
    private final ClassDomainService classDomainService;
    private final Random random = new Random();

    // Create
    @Transactional
    public ClassResponse create(ClassRequest request) {
        String userId = SecurityUtil.getCurrentUserId();

        ClassRoom classRoom = classDomainService.createClass(request, userId);
        classRoomRepository.save(classRoom);

        classDomainService.saveTags(classRoom, request.tags());

        return ClassMapper.toResponse(classRoom);
    }

    // Update
    @Transactional
    public ClassResponse update(Long classId, ClassRequest request) {
        String userId = SecurityUtil.getCurrentUserId();

        ClassRoom classRoom = classRoomRepository.findById(classId)
                .orElseThrow(() -> new NotFoundException("Class not found"));
        classDomainService.assertMentor(classRoom, userId);

        classRoom.update(request.title(), request.description(), request.difficulty(), request.status());

        classDomainService.replaceTags(classRoom, request.tags());

        return ClassMapper.toResponse(classRoom);
    }

    // Delete
    @Transactional
    public void delete(Long classId) {
        String userId = SecurityUtil.getCurrentUserId();

        ClassRoom classRoom = classRoomRepository.findById(classId)
                .orElseThrow(() -> new NotFoundException("Class not found"));
        classDomainService.assertMentor(classRoom, userId);
        classRoomRepository.delete(classRoom);
    }
}
