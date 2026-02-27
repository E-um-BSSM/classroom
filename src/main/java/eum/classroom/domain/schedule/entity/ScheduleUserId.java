package eum.classroom.domain.schedule.entity;

import jakarta.persistence.Embeddable;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PUBLIC)
@EqualsAndHashCode
public class ScheduleUserId implements Serializable {

    @Column(name = "schedule_id")
    private Long scheduleId;

    @Column(name = "user_id")
    private String userId;
}
