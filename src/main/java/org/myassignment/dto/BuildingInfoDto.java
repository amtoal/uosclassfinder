
package org.myassignment.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BuildingInfoDto {

    @JsonProperty("BUILDING_NM")
    private String buildingName;

    @JsonProperty("BUILDING")
    private String building;

    @JsonProperty("SPCE_NM")
    private String spaceName;

    @JsonProperty("ROOM_NM")
    private String roomName;

    @JsonProperty("ROOM_CD")
    private String roomCode;
    public String getBuildingName() { return buildingName; }
    public void setBuildingName(String buildingName) { this.buildingName = buildingName; }
    public String getBuilding() { return building; }
    public void setBuilding(String building) { this.building = building; }
    public String getSpaceName() { return spaceName; }
    public void setSpaceName(String spaceName) { this.spaceName = spaceName; }
    public String getRoomName() { return roomName; }
    public void setRoomName(String roomName) { this.roomName = roomName; }
    public String getRoomCode() { return roomCode; }
    public void setRoomCode(String roomCode) { this.roomCode = roomCode; }
}
