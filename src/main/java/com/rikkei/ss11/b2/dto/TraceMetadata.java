package com.rikkei.ss11.b2.dto;

import java.util.List;

public record TraceMetadata(
        String userId,
        String sessionId,
        String environment,
        List<String> tags
) {
    public TraceMetadata {
        if (userId == null || userId.isBlank()) {
            throw new IllegalArgumentException("userId không được để trống.");
        }
        if (sessionId == null || sessionId.isBlank()) {
            throw new IllegalArgumentException("sessionId không được để trống.");
        }
        if (environment == null || environment.isBlank()) {
            environment = "PRODUCTION";
        }
        if (tags == null) {
            tags = List.of();
        }
    }
}
