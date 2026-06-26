package com.qrcode.qrcode_generator.service;

import com.qrcode.qrcode_generator.dto.QrCodeRequest;
import com.qrcode.qrcode_generator.dto.QrCodeResponse;
import com.qrcode.qrcode_generator.entity.QrCode;
import com.qrcode.qrcode_generator.exception.BadResquestException;
import com.qrcode.qrcode_generator.repository.QrCodeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class QrCodeServiceTest {

    private static final String URL_DEFAULT = "https://your-website.com";

    @Mock
    private QrCodeRepository repository;

    @InjectMocks
    private QrCodeService service;

    private QrCodeRequest validRequest;

    @BeforeEach
    void setUp() {
        validRequest = new QrCodeRequest(URL_DEFAULT, 300, 300, 1, "M");
    }

    @Test
    void shouldGenerateQrCodeSuccessfully() {
        when(repository.saveAndFlush(any())).thenReturn(new QrCode());

        QrCodeResponse response = service.generate(validRequest);

        assertNotNull(response);
        assertNotNull(response.base64Image());
        assertFalse(response.base64Image().isBlank());
        verify(repository, times(1)).saveAndFlush(any());
    }

    @Test
    void shouldThrowWhenContentIsNull() {
        QrCodeRequest request = new QrCodeRequest(null, 300, 300, 1, "M");
        assertThrows(BadResquestException.class, () -> service.generate(request));
    }

    @Test
    void shouldThrowWhenContentIsBlank() {
        QrCodeRequest request = new QrCodeRequest("  ", 300, 300, 1, "M");
        assertThrows(BadResquestException.class, () -> service.generate(request));
    }

    @Test
    void shouldThrowWhenContentIsInvalid() {
        QrCodeRequest request = new QrCodeRequest("ab", 300, 300, 1, "M");
        assertThrows(BadResquestException.class, () -> service.generate(request));
    }

    @Test
    void shouldReturnAllWhenContentParamIsNull() {
        QrCode entity = new QrCode();
        entity.setContent(URL_DEFAULT);

        when(repository.findAll()).thenReturn(List.of(entity));

        var result = service.findAll(null);

        assertFalse(result.isEmpty());
        verify(repository, times(1)).findAll();
    }

    @Test
    void shouldFilterByContentParam() {
        QrCode entity = new QrCode();
        entity.setContent(URL_DEFAULT);

        when(repository.findByContentContainingIgnoreCase("your")).thenReturn(List.of(entity));

        var result = service.findAll("your");

        assertFalse(result.isEmpty());
        verify(repository, times(1)).findByContentContainingIgnoreCase("your");
    }
}