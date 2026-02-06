package com.company.groupware.approval.repository;

import com.company.groupware.approval.entity.ApprovalLine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApprovalLineRepository extends JpaRepository<ApprovalLine, Long> {

    List<ApprovalLine> findByApprovalIdOrderBySortOrderAsc(Long approvalId);
}
