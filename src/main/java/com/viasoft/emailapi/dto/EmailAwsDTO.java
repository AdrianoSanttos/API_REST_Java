package com.viasoft.emailapi.dto;

// Classe que representa o DTO específico para o serviço AWS
public class EmailAwsDTO {
    private String recipient; // Max 45
    private String recipientName; // Max 60
    private String sender; // Max 45
    private String subject; // Max 120
    private String content; // Max 256

    public EmailAwsDTO() {}

    public String getRecipient() {
        return recipient;
    }
    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }
    public String getRecipientName() {
        return recipientName;
    }
    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }
    public String getSender() {
        return sender;
    }
    public void setSender(String sender) {
        this.sender = sender;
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
