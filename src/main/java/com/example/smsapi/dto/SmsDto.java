package com.example.smsapi.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.List;

public class SmsDto {

    @JsonProperty("@UDH")
    @Size(max = 12)
    private String UDH = "0";

    @JsonProperty("@CODING")
    @Size(max = 1)
    private String CODING = "1";

    @JsonProperty("PROPERTY")
    private Integer PROPERTY = 0;

    @JsonProperty("@ID")
    @NotBlank
    @Size(max = 10)
    private String ID;

    @JsonProperty("@TEXT")
    @NotBlank
    @Size(max = 1000)
    private String TEXT;

    // Keep SEND_ON as string for flexible parsing
    @JsonProperty("SEND_ON")
    private String SEND_ON;

    @JsonProperty("ADDRESS")
    @NotEmpty
    @Valid
    private List<AddressDto> ADDRESS;

    public String getUDH() {
        return UDH;
    }

    public void setUDH(String UDH) {
        this.UDH = UDH;
    }

    public String getCODING() {
        return CODING;
    }

    public void setCODING(String CODING) {
        this.CODING = CODING;
    }

    public Integer getPROPERTY() {
        return PROPERTY;
    }

    public void setPROPERTY(Integer PROPERTY) {
        this.PROPERTY = PROPERTY;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getTEXT() {
        return TEXT;
    }

    public void setTEXT(String TEXT) {
        this.TEXT = TEXT;
    }

    public String getSEND_ON() {
        return SEND_ON;
    }

    public void setSEND_ON(String SEND_ON) {
        this.SEND_ON = SEND_ON;
    }

    public List<AddressDto> getADDRESS() {
        return ADDRESS;
    }

    public void setADDRESS(List<AddressDto> ADDRESS) {
        this.ADDRESS = ADDRESS;
    }
}
