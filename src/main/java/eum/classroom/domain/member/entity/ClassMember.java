package eum.classroom.domain.member.entity;

import eum.classroom.domain.classroom.entity.ClassRoom;
import eum.classroom.global.constclass.ClassRole;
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
    private ClassRole role = ClassRole.MENTEE;

    @CreationTimestamp
    @Column(nullable = false, name = "joined_at")
    private LocalDateTime joinedAt;
}
