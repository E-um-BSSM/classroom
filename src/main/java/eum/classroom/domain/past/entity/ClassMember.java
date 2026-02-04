package eum.classroom.domain.past.entity;

import eum.classroom.global.constclass.ClassroomRole;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "class_members")
@Getter
@EqualsAndHashCode(of = "id")
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ClassMember {

    @EmbeddedId
    private ClassMemberId id;

    @MapsId("classId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "class_id")
    private ClassRoom classRoom;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    @Column(nullable = false)
    private ClassroomRole role = ClassroomRole.MENTEE;

    @CreationTimestamp
    @Column(nullable = false, name = "joined_at")
    private LocalDateTime joinedAt;
}
