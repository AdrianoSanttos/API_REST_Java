package com.viasoft.emailapi.dto;

// Classe que representa o DTO específico para o serviço OCI
public class EmailOciDTO {
    private String recipientEmail; // Max 40
    private String recipientName; // Max 50
    private String senderEmail; // Max 40
    private String subject; // Max 100
    private String body; // Max 250

    public EmailOciDTO() {}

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
    public String getBody() {
        return body;
    }
    public void setBody(String body) {
        this.body = body;
    }
}
