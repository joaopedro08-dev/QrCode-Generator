package com.qrcode.qrcode_generator.dto;

public record QrCodeRequest(
        String content,
        Integer width,
        Integer height,
        Integer margin,
        String errorCorrection
) {
    public QrCodeRequest {
        if (width == null) width = 300;
        if (height == null) height = 300;
        if (margin == null) margin = 1;
        if (errorCorrection == null) errorCorrection = "M";
    }
}