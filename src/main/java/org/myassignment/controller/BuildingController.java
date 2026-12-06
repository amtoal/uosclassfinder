package org.myassignment.controller;

import org.myassignment.dto.*;
import org.myassignment.service.ClassroomService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api")
public class BuildingController {
    private final ClassroomService classroomService;

    public BuildingController(ClassroomService classroomService) {
        this.classroomService = classroomService;
    }

    @GetMapping("/buildings")
    public List<BuildingResponse> getBuildings() {
        return classroomService.getBuildings();
    }

    @GetMapping("/classrooms/available")
    public List<ClassroomAvailabilityResponse> getAvailableClassrooms(
            @RequestParam Long buildingId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam @DateTimeFormat(pattern = "HH:mm") LocalTime startTime,
            @RequestParam @DateTimeFormat(pattern = "HH:mm") LocalTime endTime) {
        return classroomService.getAvailableClassrooms(buildingId, date, startTime, endTime);
    }

    @GetMapping("/buildings/{buildingId}/availability")
    public BuildingAvailabilityResponse getBuildingAvailability(
            @PathVariable Long buildingId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam @DateTimeFormat(pattern = "HH:mm") LocalTime startTime,
            @RequestParam @DateTimeFormat(pattern = "HH:mm") LocalTime endTime) {
        return classroomService.getBuildingAvailability(buildingId, date, startTime, endTime);
    }

    @GetMapping("/classrooms/{classroomId}/schedules")
    public List<ScheduleResponse> getSchedules(
            @PathVariable Long classroomId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return classroomService.getClassroomSchedules(classroomId, date);
    }

    @GetMapping("/health")
    public String health() {
        return "UOS Classroom Backend is running!";
    }
}
