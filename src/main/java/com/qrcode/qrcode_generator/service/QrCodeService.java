package com.qrcode.qrcode_generator.service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.qrcode.qrcode_generator.dto.QrCodeHistoryResponse;
import com.qrcode.qrcode_generator.dto.QrCodeRequest;
import com.qrcode.qrcode_generator.dto.QrCodeResponse;
import com.qrcode.qrcode_generator.entity.QrCode;
import com.qrcode.qrcode_generator.exception.BadResquestException;
import com.qrcode.qrcode_generator.repository.QrCodeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class QrCodeService {

    private final QrCodeRepository repository;

    private static final String CONTENT_PATTERN = "^(https?://\\S+|\\S{3,500})$";

    public List<QrCodeHistoryResponse> findAll(String content) {
        List<QrCode> result = (content != null && !content.isBlank())
                ? repository.findByContentContainingIgnoreCase(content)
                : repository.findAll();

        return result.stream()
                .map(QrCodeHistoryResponse::from)
                .toList();
    }

    public QrCodeResponse generate(QrCodeRequest request) {
        String content = applyQrCodeInput(request.content());
        Map<EncodeHintType, Object> hints = buildHints(request);

        try {
            QRCodeWriter writer = new QRCodeWriter();
            BitMatrix matrix = writer.encode(content, BarcodeFormat.QR_CODE,
                    request.width(), request.height(), hints);

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            MatrixToImageWriter.writeToStream(matrix, "PNG", out);

            String base64 = toBase64(out);
            saveQrCode(request, base64, content);

            return new QrCodeResponse(base64, request.width(), request.height(),
                    request.margin(), request.errorCorrection(), LocalDateTime.now());
        } catch (WriterException | IOException e) {
            throw new RuntimeException("Erro ao gerar o QR Code.", e);
        }
    }

    private String applyQrCodeInput(String content) {
        if (content == null || content.isBlank())
            throw new BadResquestException("Content não pode ser vazio.");

        String trimmed = content.trim();

        if (!trimmed.matches(CONTENT_PATTERN))
            throw new BadResquestException("Content inválido: deve ser uma URL válida ou texto entre 3 e 500 caracteres.");

        return trimmed;
    }

    private void saveQrCode(QrCodeRequest request, String base64, String content) {
        QrCode entity = new QrCode();
        entity.setContent(content);
        entity.setBase64Image(base64);
        entity.setWidth(request.width());
        entity.setHeight(request.height());
        entity.setMargin(request.margin());
        entity.setErrorCorrection(request.errorCorrection());
        repository.saveAndFlush(entity);
    }

    private Map<EncodeHintType, Object> buildHints(QrCodeRequest request) {
        Map<EncodeHintType, Object> hints = new HashMap<>();
        hints.put(EncodeHintType.MARGIN, request.margin());
        hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel
                .valueOf(request.errorCorrection()));
        hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
        return hints;
    }

    private String toBase64(ByteArrayOutputStream out) {
        return Base64.getEncoder().encodeToString(out.toByteArray());
    }
}