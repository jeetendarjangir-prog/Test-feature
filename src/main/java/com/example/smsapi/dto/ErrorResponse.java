package com.example.smsapi.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.HashMap;
import java.util.Map;

public class ErrorResponse {

    @JsonProperty("ERROR")
    private Map<String, Object> ERROR;

    public ErrorResponse() {
    }

    public ErrorResponse(Map<String, Object> ERROR) {
        this.ERROR = ERROR;
    }

    public Map<String, Object> getERROR() {
        return ERROR;
    }

    public void setERROR(Map<String, Object> ERROR) {
        this.ERROR = ERROR;
    }

    public static ErrorResponse simple(int code, String message, String seq) {
        Map<String, Object> m = new HashMap<>();
        m.put("SEQ", seq);
        m.put("CODE", code);
        m.put("MESSAGE", message);
        return new ErrorResponse(m);
    }
}
