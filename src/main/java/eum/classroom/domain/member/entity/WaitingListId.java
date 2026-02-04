package eum.classroom.domain.member.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@EqualsAndHashCode
public class WaitingListId implements Serializable {
    @Column(name = "classroom_id")
    private Long classroomId;

    @Column(name = "user_id")
    private String userId;
}
