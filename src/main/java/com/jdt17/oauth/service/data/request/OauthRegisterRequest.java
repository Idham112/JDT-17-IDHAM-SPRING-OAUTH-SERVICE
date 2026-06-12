package com.jdt17.oauth.service.data.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OauthRegisterRequest {

    @JsonProperty("email")
    @NotBlank(message = "{email.required}")
    @Email(message = "{email.invalid}")
    private String oauthRegisterRequestEmail;

    @JsonProperty("password")
    @NotBlank(message = "{password.required}")
    @Size(min = 8, message = "Minimum 8 characters in password")
    private String oauthRegisterRequestPassword;

    @JsonProperty("full_name")
    @NotBlank(message = "Full name is required")
    private String oauthRegisterRequestFullName;
}