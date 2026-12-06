package org.myassignment.repository;

import org.myassignment.entity.Classroom;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ClassroomRepository extends JpaRepository<Classroom, Long> {
    List<Classroom> findByBuilding_Id(Long buildingId);
}
