package com.example.smsapi.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class SmsRequest {

    @JsonProperty("@VER")
    private String ver;

    @JsonProperty("USER")
    @NotNull
    @Valid
    private UserDto user;

    @JsonProperty("SMS")
    @NotNull
    @Valid
    private List<SmsDto> SMS;

    public String getVer() {
        return ver;
    }

    public void setVer(String ver) {
        this.ver = ver;
    }

    public UserDto getUser() {
        return user;
    }

    public void setUser(UserDto user) {
        this.user = user;
    }

    public List<SmsDto> getSMS() {
        return SMS;
    }

    public void setSMS(List<SmsDto> SMS) {
        this.SMS = SMS;
    }
}
