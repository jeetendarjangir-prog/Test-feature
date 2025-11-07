package com.example.smsapi.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

public class MessageAckResponse {

    @JsonProperty("MESSAGEACK")
    private Map<String, Object> MESSAGEACK;

    public MessageAckResponse() {
    }

    public MessageAckResponse(Map<String, Object> MESSAGEACK) {
        this.MESSAGEACK = MESSAGEACK;
    }

    public Map<String, Object> getMESSAGEACK() {
        return MESSAGEACK;
    }

    public void setMESSAGEACK(Map<String, Object> MESSAGEACK) {
        this.MESSAGEACK = MESSAGEACK;
    }
}
