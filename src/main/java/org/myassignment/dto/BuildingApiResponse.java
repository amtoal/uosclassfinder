
package org.myassignment.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class BuildingApiResponse {

    @JsonProperty("INFO")
    private List<BuildingInfoDto> info;
    public List<BuildingInfoDto> getInfo() { return info; }
    public void setInfo(List<BuildingInfoDto> info) { this.info = info; }
}
