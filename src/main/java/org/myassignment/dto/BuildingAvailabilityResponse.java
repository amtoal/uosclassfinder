package org.myassignment.dto;

public record BuildingAvailabilityResponse(
        Long buildingId,
        String buildingName,
        int totalClassrooms,
        int availableClassrooms,
        String ledColor,
        String ledMessage
) {}
