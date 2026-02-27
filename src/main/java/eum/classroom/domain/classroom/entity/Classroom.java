package eum.classroom.domain.classroom.entity;

import eum.classroom.domain.member.entity.ClassroomMember;
import eum.classroom.global.constclass.AccessScope;
import eum.classroom.global.constclass.ClassroomStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
@Getter
@Table(name = "classrooms")
public class Classroom {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // 클래스 고유 아이디

    @Column(nullable = false)
    private String title; // 클래스 제목

    @Column(nullable = false)
    private String description; // 클래스 부가설명

    @Column(name = "classroom_code")
    private String classroomCode; // 클래스 초대코드 (만료 있음!)

    @Builder.Default
    @Column(name = "difficulty", nullable = false, columnDefinition = "bigint default 0")
    private Long difficulty = 0L; // 클래스 난이도 [0은 측정안됨]

    @Enumerated(EnumType.STRING)
    @Builder.Default
    @Column(nullable = false, name = "access_scope")
    private AccessScope accessScope = AccessScope.PRIVATE; // 클래스 공개 범위

    @Enumerated(EnumType.STRING)
    @Builder.Default
    @Column(nullable = false, name = "status")
    private ClassroomStatus classroomStatus = ClassroomStatus.ARCHIVED; // 클래스 현재 상태

    @Column(nullable = false, name = "created_by")
    private String createdBy; // 클래스 만든 사용자 고유 아이디

    @CreationTimestamp
    @Column(nullable = false, name = "created_at")
    private LocalDateTime createdAt; // 클래스 생성 시간

    @Builder.Default
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true) // No mappedBy
    @JoinColumn(name = "classroom_id", referencedColumnName = "id", insertable = false, updatable = false) // The foreign key in ClassroomMember points to Classroom's ID
    private List<ClassroomMember> classroomMembers = new ArrayList<>(); // 클래스 맴버와의 매핑

    @Builder.Default
    @OneToMany(mappedBy = "classroom", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ClassroomTag> classroomTags = new ArrayList<>(); // 클래스 태그와의 매핑


    public void update(String title, String description, Long difficulty, AccessScope accessScope, ClassroomStatus status) {
        this.title = title;
        this.description = description;
        this.difficulty = difficulty;
        this.accessScope = accessScope;
        this.classroomStatus = status;
    }

    public void updateClassroomCode(String code) {
        this.classroomCode = code;
    }
}
