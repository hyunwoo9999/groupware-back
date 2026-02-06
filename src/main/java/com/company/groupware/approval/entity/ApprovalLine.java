package com.company.groupware.approval.entity;

import com.company.groupware.org.entity.User;
import jakarta.persistence.*;
import lombok.*;

/**
 * 결재선(결재 단계) 엔티티.
 */
@Entity
@Table(name = "approval_line")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApprovalLine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "approval_id", nullable = false)
    private Approval approval;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "approver_id", nullable = false)
    private User approver;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, columnDefinition = "VARCHAR(20)")
    private LineStatus status;

    @Column(columnDefinition = "TEXT")
    private String comment;

    public enum LineStatus {
        PENDING,
        APPROVED,
        REJECTED
    }
}
