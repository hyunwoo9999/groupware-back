package com.company.groupware.attendance.controller;

import com.company.groupware.attendance.entity.Attendance;
import com.company.groupware.attendance.service.AttendanceService;
import com.company.groupware.vacation.entity.Vacation;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * 출퇴근·휴가 API (스펙: AttendanceController 하나로).
 */
@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @GetMapping("/records")
    public ResponseEntity<List<Attendance>> listRecords(
            @RequestParam Long userId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        return ResponseEntity.ok(attendanceService.findAttendanceByUserAndPeriod(userId, start, end));
    }

    @GetMapping("/records/{id}")
    public ResponseEntity<Attendance> getRecord(@PathVariable Long id) {
        return ResponseEntity.ok(attendanceService.getAttendanceById(id));
    }

    @GetMapping("/vacations")
    public ResponseEntity<List<Vacation>> listVacations(@RequestParam Long userId) {
        return ResponseEntity.ok(attendanceService.findVacationByUserId(userId));
    }

    @GetMapping("/vacations/{id}")
    public ResponseEntity<Vacation> getVacation(@PathVariable Long id) {
        return ResponseEntity.ok(attendanceService.getVacationById(id));
    }
}
