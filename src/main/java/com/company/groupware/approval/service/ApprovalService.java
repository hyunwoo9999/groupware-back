package com.company.groupware.approval.service;

import com.company.groupware.approval.entity.Approval;
import com.company.groupware.approval.repository.ApprovalRepository;
import com.company.groupware.common.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 전자결재 서비스.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ApprovalService {

    private final ApprovalRepository approvalRepository;

    public List<Approval> findByRequesterId(Long requesterId) {
        return approvalRepository.findByRequesterIdWithRequesterAndDepartment(requesterId);
    }

    public Approval getById(Long id) {
        return approvalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Approval", id));
    }
}
