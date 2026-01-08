package eum.classroom.domain.service;

import eum.classroom.domain.dto.request.AssignmentRequest;
import eum.classroom.domain.dto.response.AssignmentResponse;
import eum.classroom.domain.dto.response.AssignmentSearchResponse;
import eum.classroom.domain.entity.Assignment;
import eum.classroom.domain.repository.AssignmentRepository;
import eum.classroom.global.constclass.AssignmentStatus;
import eum.classroom.global.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AssignmentService {

    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ISO_DATE_TIME;
    private final AssignmentRepository assignmentRepository;
    private final MemberService memberService;

    @Transactional
    public AssignmentResponse create(Long classId, AssignmentRequest request, String actorId) {
        memberService.validateMentor(classId, actorId);
        LocalDate dueDate = LocalDate.parse(request.dueDate());
        Assignment assignment = Assignment.builder()
                .classId(classId)
                .title(request.title())
                .description(request.description())
                .difficulty(request.difficulty())
                .dueDate(dueDate)
                .status(AssignmentStatus.OPEN)
                .build();
        Assignment saved = assignmentRepository.save(assignment);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public Page<AssignmentSearchResponse> list(Long classId,  Pageable pageable) {
        return assignmentRepository.findByClassId(classId, pageable)
                .map(this::toSearchResponse);
    }

    @Transactional
    public AssignmentResponse update(Long assignmentId, AssignmentRequest request, String actorId) {
        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new NotFoundException("Assignment not found"));
        memberService.validateMentor(assignment.getClassId(), actorId);
        LocalDate dueDate = LocalDate.parse(request.dueDate());
        assignment.update(request.title(), request.description(), request.difficulty(), dueDate, assignment.getStatus());
        return toResponse(assignment);
    }

    @Transactional
    public void delete(Long assignmentId, String actorId) {
        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new NotFoundException("Assignment not found"));
        memberService.validateMentor(assignment.getClassId(), actorId);
        assignmentRepository.delete(assignment);
    }

    private AssignmentResponse toResponse(Assignment assignment) {
        return new AssignmentResponse(
                assignment.getId(),
                assignment.getTitle(),
                assignment.getDescription(),
                assignment.getDueDate().toString(),
                assignment.getDifficulty(),
                assignment.getCreatedAt().format(DATE_TIME_FORMATTER)
        );
    }

    private AssignmentSearchResponse toSearchResponse(Assignment assignment) {
        return new AssignmentSearchResponse(
                assignment.getId(),
                assignment.getTitle(),
                assignment.getDescription(),
                assignment.getDueDate().toString(),
                assignment.getCreatedAt().format(DATE_TIME_FORMATTER),
                assignment.getStatus().name().toLowerCase(),
                AssignmentStatus.CLOSED.equals(assignment.getStatus())
        );
    }
}
