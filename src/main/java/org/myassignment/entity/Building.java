package org.myassignment.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "buildings")
public class Building {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 30)
    private String code;

    @Column(nullable = false, length = 100)
    private String name;

    @OneToMany(mappedBy = "building", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Classroom> classrooms = new ArrayList<>();

    protected Building() {}

    public Building(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public void addClassroom(Classroom classroom) {
        classrooms.add(classroom);
        classroom.setBuilding(this);
    }

    public Long getId() { return id; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public List<Classroom> getClassrooms() { return classrooms; }
    public void setCode(String code) { this.code = code; }
    public void setName(String name) { this.name = name; }
}
