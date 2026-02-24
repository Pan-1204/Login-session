package com.example.lab8.Service;

import lombok.Builder;
import lombok.Data;
// Bài 1 và 3
public interface MailService {

    @Data
    @Builder
    public static class Mail {
        @Builder.Default
        private String from = "WebShop <khanh2742006@gmail.com>";
        private String to;
        private String subject;
        private String body;
    }

    void send(Mail mail);

    default void send(String to, String subject, String body) {
        this.send(
                Mail.builder()
                        .to(to)
                        .subject(subject)
                        .body(body)
                        .build()
        );
    }
}

