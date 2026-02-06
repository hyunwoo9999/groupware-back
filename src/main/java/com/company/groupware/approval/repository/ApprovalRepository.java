package com.company.groupware.approval.repository;

import com.company.groupware.approval.entity.Approval;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ApprovalRepository extends JpaRepository<Approval, Long> {

    @Query("SELECT a FROM Approval a WHERE a.requester.id = :requesterId ORDER BY a.createdAt DESC")
    @EntityGraph(attributePaths = {"requester", "requester.department"})
    List<Approval> findByRequesterIdWithRequesterAndDepartment(@Param("requesterId") Long requesterId);
}
