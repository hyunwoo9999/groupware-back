package com.company.groupware.board.repository;

import com.company.groupware.board.entity.BoardPost;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BoardRepository extends JpaRepository<BoardPost, Long> {

    @EntityGraph(attributePaths = {"author", "author.department"})
    Page<BoardPost> findByBoardTypeOrderByIsPinnedDescCreatedAtDesc(String boardType, Pageable pageable);

    @EntityGraph(attributePaths = {"author", "author.department"})
    Page<BoardPost> findAllByOrderByIsPinnedDescCreatedAtDesc(Pageable pageable);
}
