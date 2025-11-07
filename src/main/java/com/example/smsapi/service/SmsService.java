package com.example.smsapi.service;

import com.example.smsapi.dto.*;
import org.springframework.stereotype.Service;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class SmsService {

    private static final DateTimeFormatter OUT_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").withZone(ZoneOffset.UTC);

    public MessageAckResponse processRequest(SmsRequest request) {
        // Basic credential check (replace with real auth if needed)
        if (request.getUser() == null || request.getUser().getUsername() == null || request.getUser().getPassword() == null) {
            throw new IllegalArgumentException("Missing USER credentials");
        }

        if (request.getSMS() == null || request.getSMS().isEmpty()) {
            throw new IllegalArgumentException("No SMS elements found");
        }

        // For this implementation, replicate sample behaviour: return one GUID for the first SMS element
        SmsDto first = request.getSMS().get(0);

        String submitDate = computeSubmitDate(first.getSEND_ON());

        String guid = UUID.randomUUID().toString().replace("-", "") + "TESTSMS";

        Object idValue = parseId(first.getID());

        Map<String, Object> guidObj = new HashMap<>();
        guidObj.put("SUBMITDATE", submitDate);
        guidObj.put("GUID", guid);
        guidObj.put("ID", idValue);

        return new MessageAckResponse(Map.of("GUID", guidObj));
    }

    private Object parseId(String id) {
        try {
            return Long.parseLong(id);
        } catch (Exception e) {
            return id;
        }
    }

    private String computeSubmitDate(String sendOnRaw) {
        if (sendOnRaw == null || sendOnRaw.isBlank()) {
            // now UTC
            return OUT_FMT.format(Instant.now());
        }

        // Try to parse several formats:
        // 1) Instant ISO (e.g., 2022-12-30T13:19:42Z)
        try {
            Instant inst = Instant.parse(sendOnRaw);
            return OUT_FMT.format(inst);
        } catch (Exception ignored) {}

        try {
            OffsetDateTime odt = OffsetDateTime.parse(sendOnRaw);
            return OUT_FMT.format(odt.toInstant());
        } catch (Exception ignored) {}

        try {
            ZonedDateTime zdt = ZonedDateTime.parse(sendOnRaw);
            return OUT_FMT.format(zdt.toInstant());
        } catch (Exception ignored) {}

        // Try "yyyy-MM-dd HH:mm:ss" pattern (assume system default zone)
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        try {
            LocalDateTime ldt = LocalDateTime.parse(sendOnRaw, fmt);
            ZonedDateTime zdt = ldt.atZone(ZoneId.systemDefault());
            return OUT_FMT.format(zdt.toInstant());
        } catch (Exception ignored) {}

        throw new IllegalArgumentException("SEND_ON must be in ISO date/time or 'yyyy-MM-dd HH:mm:ss' format (optionally with timezone)");
    }
}
