
package com.viasoft.emailapi.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.viasoft.emailapi.dto.EmailRequestDTO;
import com.viasoft.emailapi.service.EmailService;

@WebMvcTest(EmailController.class)
class EmailControllerTest {
    @TestConfiguration
    static class TestConfig {
        @Bean
        public EmailService emailService() {
            return new EmailService();
        }
    }
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;
    // Testa o endpoint /api/emails com dados válidos
    @Test
    void deveRetornarNoContentComDadosValidos() throws Exception {
        EmailRequestDTO dto = new EmailRequestDTO();
        dto.setRecipientEmail("destino@email.com");
        dto.setRecipientName("Destinatário");
        dto.setSenderEmail("remetente@email.com");
        dto.setSubject("Assunto");
        dto.setContent("Conteúdo do e-mail");
        mockMvc.perform(post("/api/emails")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isNoContent());
    }
    // Testa o endpoint /api/emails com campos inválidos
    @Test
    void deveRetornarBadRequestComCamposInvalidos() throws Exception {
        EmailRequestDTO dto = new EmailRequestDTO();
        // Todos os campos vazios
        mockMvc.perform(post("/api/emails")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest());
    }
}
