package eum.classroom.domain.schedule.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "schedules_user")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
@Getter
public class ScheduleUser {
    @EmbeddedId
    private ScheduleUserId id;

    @Column(name = "is_possible", nullable = false)
    private Boolean isPossible;
}
