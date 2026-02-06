package eum.classroom.domain.schedule.entity;

import jakarta.persistence.Embeddable;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.*;

@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PUBLIC)
@EqualsAndHashCode
public class ScheduleUserId {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long scheduleId;

    private String userId;
}
