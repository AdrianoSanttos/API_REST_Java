package com.viasoft.emailapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// Classe que representa a requisição de envio de e-mail
public class EmailRequestDTO {
    public EmailRequestDTO() {}
    @NotBlank
    @Email
    @Size(max = 45)
    private String recipientEmail;

    @NotBlank
    @Size(max = 60)
    private String recipientName;

    @NotBlank
    @Email
    @Size(max = 45)
    private String senderEmail;

    @NotBlank
    @Size(max = 120)
    private String subject;

    @NotBlank
    @Size(max = 256)
    private String content;
    
    // Getters e Setters
    public String getRecipientEmail() {
        return recipientEmail;
    }
    public void setRecipientEmail(String recipientEmail) {
        this.recipientEmail = recipientEmail;
    }
    public String getRecipientName() {
        return recipientName;
    }
    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }
    public String getSenderEmail() {
        return senderEmail;
    }
    public void setSenderEmail(String senderEmail) {
        this.senderEmail = senderEmail;
    }
    public String getSubject() {
        return subject;
    }
    public void setSubject(String subject) {
        this.subject = subject;
    }
    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }
}
