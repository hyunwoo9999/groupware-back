package com.company.groupware.vacation.repository;

import com.company.groupware.vacation.entity.Vacation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VacationRepository extends JpaRepository<Vacation, Long> {

    List<Vacation> findByUserIdOrderByCreatedAtDesc(Long userId);
}
