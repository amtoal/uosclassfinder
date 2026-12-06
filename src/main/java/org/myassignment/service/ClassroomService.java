package org.myassignment.service;

import org.myassignment.dto.*;
import org.myassignment.entity.*;
import org.myassignment.exception.ResourceNotFoundException;
import org.myassignment.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class ClassroomService {
    private final BuildingRepository buildingRepository;
    private final ClassroomRepository classroomRepository;
    private final ClassScheduleRepository scheduleRepository;

    public ClassroomService(BuildingRepository buildingRepository,
                            ClassroomRepository classroomRepository,
                            ClassScheduleRepository scheduleRepository) {
        this.buildingRepository = buildingRepository;
        this.classroomRepository = classroomRepository;
        this.scheduleRepository = scheduleRepository;
    }

    public List<BuildingResponse> getBuildings() {
        return buildingRepository.findAll().stream()
                .map(b -> new BuildingResponse(b.getId(), b.getCode(), b.getName(),
                        classroomRepository.findByBuilding_Id(b.getId()).size()))
                .toList();
    }

    public List<ClassroomAvailabilityResponse> getAvailableClassrooms(
            Long buildingId, LocalDate date, LocalTime startTime, LocalTime endTime) {
        validateTimeRange(startTime, endTime);
        Building building = buildingRepository.findById(buildingId)
                .orElseThrow(() -> new ResourceNotFoundException("Building not found: " + buildingId));

        List<Classroom> rooms = classroomRepository.findByBuilding_Id(buildingId);
        List<ClassSchedule> schedules =
                scheduleRepository.findByClassroom_Building_IdAndClassDate(buildingId, date);

        Set<Long> occupiedRoomIds = schedules.stream()
                .filter(s -> overlaps(s.getStartTime(), s.getEndTime(), startTime, endTime))
                .map(s -> s.getClassroom().getId())
                .collect(Collectors.toSet());

        return rooms.stream()
                .map(room -> new ClassroomAvailabilityResponse(
                        room.getId(), building.getName(), room.getRoomNumber(),
                        room.getFloor(), room.getCapacity(), !occupiedRoomIds.contains(room.getId())))
                .toList();
    }

    public BuildingAvailabilityResponse getBuildingAvailability(
            Long buildingId, LocalDate date, LocalTime startTime, LocalTime endTime) {
        List<ClassroomAvailabilityResponse> rooms =
                getAvailableClassrooms(buildingId, date, startTime, endTime);

        Building building = buildingRepository.findById(buildingId)
                .orElseThrow(() -> new ResourceNotFoundException("Building not found: " + buildingId));

        int total = rooms.size();
        int available = (int) rooms.stream().filter(ClassroomAvailabilityResponse::available).count();

        String color;
        String message;
        if (available >= 5) {
            color = "GREEN";
            message = "빈 강의실이 5개 이상입니다.";
        } else if (available >= 1) {
            color = "YELLOW";
            message = "빈 강의실이 1~4개입니다.";
        } else {
            color = "RED";
            message = "빈 강의실이 없습니다.";
        }

        return new BuildingAvailabilityResponse(building.getId(), building.getName(),
                total, available, color, message);
    }

    public List<ScheduleResponse> getClassroomSchedules(Long classroomId, LocalDate date) {
        if (!classroomRepository.existsById(classroomId)) {
            throw new ResourceNotFoundException("Classroom not found: " + classroomId);
        }
        return scheduleRepository.findByClassroom_IdAndClassDate(classroomId, date).stream()
                .map(s -> new ScheduleResponse(s.getId(), s.getCourseName(),
                        s.getClassroom().getRoomNumber(), s.getStartTime(), s.getEndTime()))
                .toList();
    }

    private boolean overlaps(LocalTime classStart, LocalTime classEnd,
                             LocalTime requestedStart, LocalTime requestedEnd) {
        return classStart.isBefore(requestedEnd) && classEnd.isAfter(requestedStart);
    }

    private void validateTimeRange(LocalTime start, LocalTime end) {
        if (start == null || end == null || !start.isBefore(end)) {
            throw new IllegalArgumentException("startTime must be earlier than endTime.");
        }
    }
}
