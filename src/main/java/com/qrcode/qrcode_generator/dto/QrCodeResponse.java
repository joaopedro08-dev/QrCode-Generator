package com.qrcode.qrcode_generator.dto;

import java.time.LocalDateTime;

public record QrCodeResponse(
        String base64Image,
        Integer width,
        Integer height,
        Integer margin,
        String errorCorrection,
        LocalDateTime generatedAt
) {}