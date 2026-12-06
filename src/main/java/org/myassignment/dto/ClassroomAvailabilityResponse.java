package org.myassignment.dto;

public record ClassroomAvailabilityResponse(
        Long classroomId,
        String buildingName,
        String roomNumber,
        Integer floor,
        Integer capacity,
        boolean available
) {}
