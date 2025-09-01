package com.viasoft.emailapi.controller;

import com.viasoft.emailapi.dto.EmailRequestDTO;
import com.viasoft.emailapi.service.EmailService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Controlador para gerenciamento de e-mails
@RestController
@RequestMapping("/api/emails")
public class EmailController {
    private final EmailService emailService;

    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }
    // Endpoint para envio de e-mail
    @PostMapping
    public ResponseEntity<Void> sendEmail(@Valid @RequestBody EmailRequestDTO request) {
        emailService.processEmail(request);
        return ResponseEntity.noContent().build();
    }
}
