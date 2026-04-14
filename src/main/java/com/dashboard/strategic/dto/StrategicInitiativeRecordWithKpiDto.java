package com.dashboard.strategic.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class StrategicInitiativeRecordWithKpiDto {

    @JsonProperty("records")
    private List<ActiveRecordWithKpi> records;

}
