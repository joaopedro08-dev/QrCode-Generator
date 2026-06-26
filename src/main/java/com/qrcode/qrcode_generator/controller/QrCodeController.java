package com.qrcode.qrcode_generator.controller;

import com.qrcode.qrcode_generator.dto.QrCodeHistoryResponse;
import com.qrcode.qrcode_generator.dto.QrCodeRequest;
import com.qrcode.qrcode_generator.dto.QrCodeResponse;
import com.qrcode.qrcode_generator.service.QrCodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/qrcode")
@RequiredArgsConstructor
public class QrCodeController {

    private final QrCodeService qrCodeService;

    @GetMapping("/history")
    public ResponseEntity<List<QrCodeHistoryResponse>> history(
            @RequestParam(required = false) String content) {
        return ResponseEntity.ok(qrCodeService.findAll(content));
    }

    @PostMapping("/generate")
    public ResponseEntity<QrCodeResponse> generateQrCode(@RequestBody QrCodeRequest request) {
        return ResponseEntity.ok(qrCodeService.generate(request));
    }
}