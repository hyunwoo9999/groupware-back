package com.company.groupware.vacation.entity;

import com.company.groupware.common.entity.BaseEntity;
import com.company.groupware.org.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

/**
 * 휴가 신청 엔티티.
 */
@Entity
@Table(name = "vacation")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vacation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20, columnDefinition = "VARCHAR(20)")
    private VacationType type;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    @Column(nullable = false)
    private Double days;

    @Column(columnDefinition = "TEXT")
    private String reason;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20, columnDefinition = "VARCHAR(20)")
    @Builder.Default
    private VacationStatus status = VacationStatus.PENDING;

    public enum VacationType {
        ANNUAL,
        SICK,
        SPECIAL,
        UNPAID
    }

    public enum VacationStatus {
        PENDING,
        APPROVED,
        REJECTED,
        CANCELLED
    }
}
