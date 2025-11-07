package com.example.smsapi.controller;

import com.example.smsapi.dto.ErrorResponse;
import com.example.smsapi.dto.MessageAckResponse;
import com.example.smsapi.dto.SmsRequest;
import com.example.smsapi.service.SmsService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/psms/servlet")
public class SmsController {

    private final SmsService smsService;

    public SmsController(SmsService smsService) {
        this.smsService = smsService;
    }

    @PostMapping(value = "/psms.JsonEservice", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> sendSms(@RequestBody @Valid SmsRequest request) {
        try {
            MessageAckResponse resp = smsService.processRequest(request);
            return ResponseEntity.ok(resp);
        } catch (IllegalArgumentException ex) {
            ErrorResponse err = ErrorResponse.simple(102, ex.getMessage(), null);
            return ResponseEntity.badRequest().body(err);
        } catch (Exception ex) {
            ErrorResponse err = ErrorResponse.simple(500, "Internal error: " + ex.getMessage(), null);
            return ResponseEntity.status(500).body(err);
        }
    }
}
