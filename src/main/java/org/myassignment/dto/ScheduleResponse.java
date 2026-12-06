package org.myassignment.dto;

import java.time.LocalTime;

public record ScheduleResponse(
        Long scheduleId,
        String courseName,
        String roomNumber,
        LocalTime startTime,
        LocalTime endTime
) {}
