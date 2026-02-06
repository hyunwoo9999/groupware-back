package com.company.groupware.attendance.service;

import com.company.groupware.attendance.entity.Attendance;
import com.company.groupware.attendance.repository.AttendanceRepository;
import com.company.groupware.common.exception.ResourceNotFoundException;
import com.company.groupware.vacation.entity.Vacation;
import com.company.groupware.vacation.repository.VacationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

/**
 * 출퇴근 + 휴가 통합 서비스 (스펙: AttendanceService 하나로).
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final VacationRepository vacationRepository;

    public List<Attendance> findAttendanceByUserAndPeriod(Long userId, LocalDate start, LocalDate end) {
        return attendanceRepository.findByUserIdAndWorkDateBetweenWithUser(userId, start, end);
    }

    public Attendance getAttendanceById(Long id) {
        return attendanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Attendance", id));
    }

    public List<Vacation> findVacationByUserId(Long userId) {
        return vacationRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public Vacation getVacationById(Long id) {
        return vacationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vacation", id));
    }
}
