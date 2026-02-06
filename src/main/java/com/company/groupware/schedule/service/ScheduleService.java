package com.company.groupware.schedule.service;

import com.company.groupware.common.exception.ResourceNotFoundException;
import com.company.groupware.schedule.entity.Schedule;
import com.company.groupware.schedule.repository.ScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

/**
 * 스케줄(캘린더) 서비스.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;

    public List<Schedule> findByOwnerAndPeriod(Long ownerId, Instant start, Instant end) {
        return scheduleRepository.findByOwnerIdAndStartAtBetweenWithOwner(ownerId, start, end);
    }

    public Schedule getById(Long id) {
        return scheduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Schedule", id));
    }
}
