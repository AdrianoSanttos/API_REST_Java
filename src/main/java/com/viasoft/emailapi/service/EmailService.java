package com.viasoft.emailapi.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.viasoft.emailapi.dto.EmailAwsDTO;
import com.viasoft.emailapi.dto.EmailOciDTO;
import com.viasoft.emailapi.dto.EmailRequestDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    @Value("${mail.integracao}")
    private String integracao;

    private final ObjectMapper objectMapper = new ObjectMapper();

    //Utiliza o ObjectMapper para serializar o objeto (EmailAwsDTO ou EmailOciDTO) 
    //em JSON e imprime o resultado no console
    public void processEmail(EmailRequestDTO request) {
        if ("AWS".equalsIgnoreCase(integracao)) {
            EmailAwsDTO awsDTO = adaptToAws(request);
            try {
                String json = objectMapper.writeValueAsString(awsDTO);
                System.out.println("[AWS] " + json);
            } catch (Exception e) {
                throw new RuntimeException("Erro ao serializar objeto AWS: " + e.getMessage(), e);
            }
        } else if ("OCI".equalsIgnoreCase(integracao)) {
            EmailOciDTO ociDTO = adaptToOci(request);
            try {
                String json = objectMapper.writeValueAsString(ociDTO);
                System.out.println("[OCI] " + json);
            } catch (Exception e) {
                throw new RuntimeException("Erro ao serializar objeto OCI: " + e.getMessage(), e);
            }
        } else {
            throw new IllegalArgumentException("Integração não suportada: " + integracao);
        }
    }
    // Adapta o EmailRequestDTO para o EmailAwsDTO
    private EmailAwsDTO adaptToAws(EmailRequestDTO req) {
        EmailAwsDTO dto = new EmailAwsDTO();
        dto.setRecipient(truncate(req.getRecipientEmail(), 45));
        dto.setRecipientName(truncate(req.getRecipientName(), 60));
        dto.setSender(truncate(req.getSenderEmail(), 45));
        dto.setSubject(truncate(req.getSubject(), 120));
        dto.setContent(truncate(req.getContent(), 256));
        return dto;
    }
    // Adapta o EmailRequestDTO para o EmailOciDTO
    private EmailOciDTO adaptToOci(EmailRequestDTO req) {
        EmailOciDTO dto = new EmailOciDTO();
        dto.setRecipientEmail(truncate(req.getRecipientEmail(), 40));
        dto.setRecipientName(truncate(req.getRecipientName(), 50));
        dto.setSenderEmail(truncate(req.getSenderEmail(), 40));
        dto.setSubject(truncate(req.getSubject(), 100));
        dto.setBody(truncate(req.getContent(), 250));
        return dto;
    }
    // Trunca o valor para o tamanho máximo especificado
    private String truncate(String value, int max) {
        if (value == null) return null;
        return value.length() > max ? value.substring(0, max) : value;
    }
}
