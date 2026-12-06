package org.myassignment.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "classrooms",
       uniqueConstraints = @UniqueConstraint(name = "uk_building_room", columnNames = {"building_id", "room_number"}))
public class Classroom {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "room_number", nullable = false, length = 30)
    private String roomNumber;

    private Integer floor;
    private Integer capacity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "building_id", nullable = false)
    private Building building;

    protected Classroom() {}

    public Classroom(String roomNumber, Integer floor, Integer capacity) {
        this.roomNumber = roomNumber;
        this.floor = floor;
        this.capacity = capacity;
    }

    public Long getId() { return id; }
    public String getRoomNumber() { return roomNumber; }
    public Integer getFloor() { return floor; }
    public Integer getCapacity() { return capacity; }
    public Building getBuilding() { return building; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    public void setFloor(Integer floor) { this.floor = floor; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public void setBuilding(Building building) { this.building = building; }
}
