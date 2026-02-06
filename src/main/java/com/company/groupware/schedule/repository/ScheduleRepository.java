package com.company.groupware.schedule.repository;

import com.company.groupware.schedule.entity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    @Query("SELECT DISTINCT s FROM Schedule s JOIN FETCH s.owner o LEFT JOIN FETCH o.department WHERE o.id = :ownerId AND s.startAt BETWEEN :start AND :end ORDER BY s.startAt ASC")
    List<Schedule> findByOwnerIdAndStartAtBetweenWithOwner(
            @Param("ownerId") Long ownerId, @Param("start") Instant start, @Param("end") Instant end);
}
