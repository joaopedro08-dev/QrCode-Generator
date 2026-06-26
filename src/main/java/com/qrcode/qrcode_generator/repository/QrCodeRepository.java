package com.qrcode.qrcode_generator.repository;

import com.qrcode.qrcode_generator.entity.QrCode;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QrCodeRepository extends JpaRepository<QrCode, Long> {
    List<QrCode> findByContentContainingIgnoreCase(String content);
}