package eum.classroom.domain.member.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Embeddable
@NoArgsConstructor
@AllArgsConstructor
public class ClassroomMemberId implements Serializable {

    @Column(name = "classroom_id")
    private Long classroomId;

    @Column(name = "user_id")
    private String userId;
}
