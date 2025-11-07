package com.example.smsapi.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserDto {

    @JsonProperty("@USERNAME")
    @NotBlank
    @Size(max = 15)
    private String username;

    @JsonProperty("@PASSWORD")
    @NotBlank
    @Size(max = 200)
    private String password;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
