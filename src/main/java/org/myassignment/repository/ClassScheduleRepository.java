package org.myassignment.repository;

import org.myassignment.entity.ClassSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface ClassScheduleRepository extends JpaRepository<ClassSchedule, Long> {
    List<ClassSchedule> findByClassroom_Building_IdAndClassDate(Long buildingId, LocalDate classDate);
    List<ClassSchedule> findByClassroom_IdAndClassDate(Long classroomId, LocalDate classDate);
}
