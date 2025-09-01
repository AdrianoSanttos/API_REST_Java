package com.viasoft.emailapi.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import com.viasoft.emailapi.dto.EmailAwsDTO;
import com.viasoft.emailapi.dto.EmailOciDTO;
import com.viasoft.emailapi.dto.EmailRequestDTO;

class EmailServiceTest {
    private EmailService emailService;

    @BeforeEach
    void setUp() {
        emailService = new EmailService();
    }
    // Testa a adaptação para o formato AWS
    @Test
    void testAdaptToAws() {
        EmailRequestDTO req = new EmailRequestDTO();
        req.setRecipientEmail("destino@email.com");
        req.setRecipientName("Destinatário");
        req.setSenderEmail("remetente@email.com");
        req.setSubject("Assunto");
        req.setContent("Conteúdo do e-mail");
        ReflectionTestUtils.setField(emailService, "integracao", "AWS");
        // Não testa processEmail pois só imprime, mas testa adaptação
        EmailAwsDTO awsDTO = ReflectionTestUtils.invokeMethod(emailService, "adaptToAws", req);
        assertEquals("destino@email.com", awsDTO.getRecipient());
        assertEquals("Destinatário", awsDTO.getRecipientName());
        assertEquals("remetente@email.com", awsDTO.getSender());
        assertEquals("Assunto", awsDTO.getSubject());
        assertEquals("Conteúdo do e-mail", awsDTO.getContent());
    }
    // Testa a adaptação para o formato OCI
    @Test
    void testAdaptToOci() {
        EmailRequestDTO req = new EmailRequestDTO();
        req.setRecipientEmail("destino@email.com");
        req.setRecipientName("Destinatário");
        req.setSenderEmail("remetente@email.com");
        req.setSubject("Assunto");
        req.setContent("Conteúdo do e-mail");
        ReflectionTestUtils.setField(emailService, "integracao", "OCI");
        EmailOciDTO ociDTO = ReflectionTestUtils.invokeMethod(emailService, "adaptToOci", req);
        assertEquals("destino@email.com", ociDTO.getRecipientEmail());
        assertEquals("Destinatário", ociDTO.getRecipientName());
        assertEquals("remetente@email.com", ociDTO.getSenderEmail());
        assertEquals("Assunto", ociDTO.getSubject());
        assertEquals("Conteúdo do e-mail", ociDTO.getBody());
    }
    // Testa a truncagem de texto
    @Test
    void testTruncate() {
        String longText = "a".repeat(100);
        String truncated = ReflectionTestUtils.invokeMethod(emailService, "truncate", longText, 10);
        assertEquals(10, truncated.length());
    }
}
