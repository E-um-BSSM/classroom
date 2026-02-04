package eum.classroom.domain.classroom.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
@Getter
@Table(name = "classroom_tag")
public class ClassroomTag {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // 클래스 태그의 고유 아이디

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "class_id", insertable = false, updatable = false)
    private Classroom classRoom; // 참조 클래스

    @Column(nullable = false)
    private String content; // 클래스 태그의 내용
}
