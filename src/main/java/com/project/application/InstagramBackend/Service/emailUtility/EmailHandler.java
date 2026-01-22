package com.project.application.InstagramBackend.Service.emailUtility;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class EmailHandler {

    @Autowired
    private JavaMailSender mailSender;

    public static void sendEmail(String toEmail, String subject, String body) {
        // For now, fallback to static instance for compatibility with existing static calls
        // TODO: refactor UserService to inject EmailHandler instead of static call
        throw new UnsupportedOperationException("Refactor to inject EmailHandler and use sendEmailInstance");
    }

    public void sendEmailInstance(String toEmail, String subject, String body) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("upabhinav569@gmail.com");
        message.setTo(toEmail);
        message.setSubject(subject);
        message.setText(body);
        mailSender.send(message);
        System.out.println("OTP sent successfully to " + toEmail);
    }
}
