package com.company.groupware.approval.controller;

import com.company.groupware.approval.entity.Approval;
import com.company.groupware.approval.service.ApprovalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 전자결재 API.
 */
@RestController
@RequestMapping("/api/approval")
@RequiredArgsConstructor
public class ApprovalController {

    private final ApprovalService approvalService;

    @GetMapping
    public ResponseEntity<List<Approval>> listByRequester(@RequestParam Long requesterId) {
        return ResponseEntity.ok(approvalService.findByRequesterId(requesterId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Approval> get(@PathVariable Long id) {
        return ResponseEntity.ok(approvalService.getById(id));
    }
}
