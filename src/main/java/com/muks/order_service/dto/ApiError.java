package com.muks.order_service.dto;


import java.time.Instant;
import java.util.Map;

public record ApiError(
        Instant timestamp,
        int status,
        String error,
        Map<String,String> fieldErrors,
        String path
) {}
