package com.project.trading.service;

public interface EmailService {
    void sendEmail(
            String to,
            String subject,
            String body
    );
}
