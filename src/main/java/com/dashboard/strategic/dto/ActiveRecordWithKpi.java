package com.dashboard.strategic.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Collections;
import java.util.List;

@Data
public class ActiveRecordWithKpi {

    @JsonProperty("strategic_initiative_id")
    private String strategicInitiativeId;

    @JsonProperty("strategic_initiative_name")
    private String strategicInitiativeName;

    @JsonProperty("is_esg")
    private Boolean isEsg;

    @JsonProperty("is_owner")
    private Boolean isOwner;

    @JsonProperty("si_status_color")
    private String statusColor;

    @JsonProperty("kpi")
    private List<String> kpi;

    @JsonProperty("trend_type")
    private String trendType;

    @JsonProperty("impact")
    private String impact;

    @JsonProperty("description")
    private String description;

    @JsonProperty("user_list")
    private List<SiUserDto> siUserDto = Collections.emptyList() ;

}
