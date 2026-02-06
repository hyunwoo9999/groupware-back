package com.company.groupware.schedule.entity;

import com.company.groupware.common.entity.BaseEntity;
import com.company.groupware.org.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

/**
 * 일정 엔티티.
 */
@Entity
@Table(name = "schedule")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Schedule extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "start_at", nullable = false)
    private Instant startAt;

    @Column(name = "end_at", nullable = false)
    private Instant endAt;

    @Column(length = 50)
    private String location;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    @Column(name = "is_all_day")
    private Boolean isAllDay;

    @Column(length = 20)
    private String color;
}
