package com.dashboard.strategic.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class SiUserDto {

    @JsonProperty("user_id")
    private String userId;

    @JsonProperty("user_name")
    private String userName;

    @JsonProperty("user_photo")
    private String userPhoto;

    @JsonProperty("user_group")
    private String userGroup;

    @JsonProperty("owner")
    private String owner;

    @JsonProperty("is_checked")
    private boolean is_checked;
}
