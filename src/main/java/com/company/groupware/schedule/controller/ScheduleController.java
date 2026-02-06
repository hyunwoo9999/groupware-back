package com.company.groupware.schedule.controller;

import com.company.groupware.schedule.entity.Schedule;
import com.company.groupware.schedule.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

/**
 * 스케줄(캘린더) API.
 */
@RestController
@RequestMapping("/api/schedule")
@RequiredArgsConstructor
public class ScheduleController {

    private final ScheduleService scheduleService;

    @GetMapping
    public ResponseEntity<List<Schedule>> list(
            @RequestParam Long ownerId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant end) {
        return ResponseEntity.ok(scheduleService.findByOwnerAndPeriod(ownerId, start, end));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Schedule> get(@PathVariable Long id) {
        return ResponseEntity.ok(scheduleService.getById(id));
    }
}
