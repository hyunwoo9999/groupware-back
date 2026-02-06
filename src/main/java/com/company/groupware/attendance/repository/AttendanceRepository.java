package com.company.groupware.attendance.repository;

import com.company.groupware.attendance.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    @Query("SELECT a FROM Attendance a JOIN FETCH a.user u LEFT JOIN FETCH u.department WHERE u.id = :userId AND a.workDate BETWEEN :start AND :end ORDER BY a.workDate DESC")
    List<Attendance> findByUserIdAndWorkDateBetweenWithUser(
            @Param("userId") Long userId, @Param("start") LocalDate start, @Param("end") LocalDate end);

    List<Attendance> findByUserIdAndWorkDateBetweenOrderByWorkDateDesc(Long userId, LocalDate start, LocalDate end);

    Optional<Attendance> findByUserIdAndWorkDate(Long userId, LocalDate workDate);
}
