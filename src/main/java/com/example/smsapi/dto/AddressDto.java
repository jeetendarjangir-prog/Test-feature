package com.example.smsapi.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AddressDto {

    @JsonProperty("@FROM")
    @Size(max = 10)
    private String FROM;

    @JsonProperty("@TO")
    @NotBlank
    @Size(max = 20)
    private String TO;

    @JsonProperty("@SEQ")
    @NotBlank
    private String SEQ; // keep as string to accept large ints

    @JsonProperty("@TAG")
    @Size(max = 50)
    private String TAG;

    @JsonProperty("@CUSTOM1")
    @Size(max = 50)
    private String CUSTOM1;

    @JsonProperty("@CUSTOM2")
    @Size(max = 50)
    private String CUSTOM2;

    public String getFROM() {
        return FROM;
    }

    public void setFROM(String FROM) {
        this.FROM = FROM;
    }

    public String getTO() {
        return TO;
    }

    public void setTO(String TO) {
        this.TO = TO;
    }

    public String getSEQ() {
        return SEQ;
    }

    public void setSEQ(String SEQ) {
        this.SEQ = SEQ;
    }

    public String getTAG() {
        return TAG;
    }

    public void setTAG(String TAG) {
        this.TAG = TAG;
    }

    public String getCUSTOM1() {
        return CUSTOM1;
    }

    public void setCUSTOM1(String CUSTOM1) {
        this.CUSTOM1 = CUSTOM1;
    }

    public String getCUSTOM2() {
        return CUSTOM2;
    }

    public void setCUSTOM2(String CUSTOM2) {
        this.CUSTOM2 = CUSTOM2;
    }
}
