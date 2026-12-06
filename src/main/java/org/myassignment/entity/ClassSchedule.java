package org.myassignment.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "class_schedules",
       indexes = @Index(name = "idx_schedule_date_classroom", columnList = "class_date,classroom_id"))
public class ClassSchedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "course_name", nullable = false, length = 150)
    private String courseName;

    @Column(name = "class_date", nullable = false)
    private LocalDate classDate;

    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "classroom_id", nullable = false)
    private Classroom classroom;

    protected ClassSchedule() {}

    public ClassSchedule(String courseName, LocalDate classDate, LocalTime startTime,
                         LocalTime endTime, Classroom classroom) {
        this.courseName = courseName;
        this.classDate = classDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.classroom = classroom;
    }

    public Long getId() { return id; }
    public String getCourseName() { return courseName; }
    public LocalDate getClassDate() { return classDate; }
    public LocalTime getStartTime() { return startTime; }
    public LocalTime getEndTime() { return endTime; }
    public Classroom getClassroom() { return classroom; }
}
