package com.company.groupware.board.entity;

import com.company.groupware.common.entity.BaseEntity;
import com.company.groupware.org.entity.User;
import jakarta.persistence.*;
import lombok.*;

/**
 * 게시글 엔티티.
 */
@Entity
@Table(name = "board_post")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BoardPost extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 300)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private User author;

    @Column(name = "board_type", length = 30)
    private String boardType;

    @Column(name = "view_count")
    @Builder.Default
    private Integer viewCount = 0;

    @Column(name = "is_pinned")
    private Boolean isPinned;
}
