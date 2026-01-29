package eum.classroom.domain.service;

import eum.classroom.domain.dto.request.ClassSearchRequest;
import eum.classroom.domain.dto.response.ClassResponse;
import eum.classroom.domain.entity.ClassRoom;
import eum.classroom.domain.entity.ClassTag;
import eum.classroom.domain.repository.ClassRoomRepository;
import eum.classroom.domain.repository.ClassTagRepository;
import eum.classroom.global.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClassReadService {

    private final ClassRoomRepository classRoomRepository;
    private final ClassTagRepository classTagRepository;

    @Transactional(readOnly = true)
    public Page<ClassResponse> getClassList(ClassSearchRequest request, Pageable pageable) {
        // 간단히 전체 목록 반환. 추후 조건 필터 추가.
        return classRoomRepository.findAll(pageable).map(ClassMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public ClassResponse getClass(Long classId) {
        ClassRoom classRoom = classRoomRepository.findById(classId)
                .orElseThrow(() -> new NotFoundException("Class not found"));

        return ClassMapper.toResponse(classRoom);
    }
}
