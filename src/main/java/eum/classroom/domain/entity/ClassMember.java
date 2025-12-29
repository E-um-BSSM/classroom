package eum.classroom.domain.entity;

import eum.classroom.global.constclass.ClassRole;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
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

    @Builder.Default
    @Column(nullable = false)
    private ClassRole role = ClassRole.MENTEE;

    @CreationTimestamp
    @Column(nullable = false, name = "joined_at")
    private LocalDateTime joinedAt;
}
