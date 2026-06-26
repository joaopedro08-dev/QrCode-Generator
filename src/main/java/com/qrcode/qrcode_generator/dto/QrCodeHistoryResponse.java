package com.qrcode.qrcode_generator.dto;

import com.qrcode.qrcode_generator.entity.QrCode;
import java.time.LocalDateTime;

public record QrCodeHistoryResponse(
        Long id,
        String content,
        Integer width,
        Integer height,
        Integer margin,
        String errorCorrection,
        LocalDateTime createdAt
) {
    public static QrCodeHistoryResponse from(QrCode entity) {
        return new QrCodeHistoryResponse(
                entity.getId(),
                entity.getContent(),
                entity.getWidth(),
                entity.getHeight(),
                entity.getMargin(),
                entity.getErrorCorrection(),
                entity.getCreatedAt()
        );
    }
}