package com.qrcode.qrcode_generator.controller;

import com.qrcode.qrcode_generator.dto.QrCodeRequest;
import com.qrcode.qrcode_generator.dto.QrCodeResponse;
import com.qrcode.qrcode_generator.exception.BadResquestException;
import com.qrcode.qrcode_generator.service.QrCodeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(QrCodeController.class)
class QrCodeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private QrCodeService service;

    @Test
    void shouldReturn200WhenGenerateSuccess() throws Exception {
        QrCodeRequest request = new QrCodeRequest("https://your-website.com", 300, 300, 1, "M");
        QrCodeResponse response = new QrCodeResponse("base64string", 300, 300, 1, "M", LocalDateTime.now());

        when(service.generate(any())).thenReturn(response);

        mockMvc.perform(post("/qrcode/generate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.base64Image").value("base64string"));
    }

    @Test
    void shouldReturn400WhenContentIsInvalid() throws Exception {
        QrCodeRequest request = new QrCodeRequest("ab", 300, 300, 1, "M");

        when(service.generate(any())).thenThrow(new BadResquestException("Content inválido."));

        mockMvc.perform(post("/qrcode/generate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturn200WhenHistoryIsEmpty() throws Exception {
        when(service.findAll(null)).thenReturn(List.of());

        mockMvc.perform(get("/qrcode/history"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }
}