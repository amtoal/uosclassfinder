
package org.myassignment.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class TimetableApiResponse {

    @JsonProperty("INFO")
    private List<UosTimetableDto> info;
    public List<UosTimetableDto> getInfo() { return info; }
    public void setInfo(List<UosTimetableDto> info) { this.info = info; }
}
