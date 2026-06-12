package com.jdt17.oauth.service.data.response.module;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class OauthRegisterResponse {

    @JsonProperty("user_id")
    private UUID userId;

    @JsonProperty("message")
    private String message;
}