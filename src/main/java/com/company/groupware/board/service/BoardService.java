package com.company.groupware.board.service;

import com.company.groupware.board.entity.BoardPost;
import com.company.groupware.board.repository.BoardRepository;
import com.company.groupware.common.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 게시판 서비스.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BoardService {

    private final BoardRepository boardRepository;

    public Page<BoardPost> findByBoardType(String boardType, Pageable pageable) {
        if (boardType == null || "general".equalsIgnoreCase(boardType)) {
            return boardRepository.findAllByOrderByIsPinnedDescCreatedAtDesc(pageable);
        }
        return boardRepository.findByBoardTypeOrderByIsPinnedDescCreatedAtDesc(boardType, pageable);
    }

    public BoardPost getById(Long id) {
        return boardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("BoardPost", id));
    }
}
