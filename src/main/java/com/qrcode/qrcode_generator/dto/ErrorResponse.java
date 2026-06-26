package com.qrcode.qrcode_generator.dto;

import java.time.LocalDateTime;

public record ErrorResponse(
        Integer status,
        String message,
        Boolean success,
        LocalDateTime timestamp
) {}