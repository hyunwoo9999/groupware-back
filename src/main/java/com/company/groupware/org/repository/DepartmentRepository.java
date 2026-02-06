package com.company.groupware.org.repository;

import com.company.groupware.org.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    @Query("SELECT d FROM Department d LEFT JOIN FETCH d.parent ORDER BY d.sortOrder ASC, d.id ASC")
    List<Department> findAllWithParentOrderBySortOrderAsc();

    boolean existsByCode(String code);
}
