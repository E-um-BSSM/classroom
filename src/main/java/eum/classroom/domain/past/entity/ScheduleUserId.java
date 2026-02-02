package eum.classroom.domain.past.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;
import java.io.Serializable;

@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@EqualsAndHashCode
public class ScheduleUserId implements Serializable {
    @Column(name = "schedule_id")
    private Long scheduleId;

    @Column(name = "user_id")
    private String userId;
}
