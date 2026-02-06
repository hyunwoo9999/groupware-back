package com.company.groupware.board.controller;

import com.company.groupware.board.entity.BoardPost;
import com.company.groupware.board.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 게시판 API.
 */
@RestController
@RequestMapping("/api/board")
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;

    @GetMapping
    public ResponseEntity<Page<BoardPost>> list(
            @RequestParam(defaultValue = "general") String boardType,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(boardService.findByBoardType(boardType, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BoardPost> get(@PathVariable Long id) {
        return ResponseEntity.ok(boardService.getById(id));
    }
}
