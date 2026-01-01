package com.example.email.user.service;

import com.example.email.user.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
@Service
public class MailServiceImpljava implements MailService
{

    @Autowired
    private JavaMailSender mailSender;

    @Override
    public void sendWelcomeMail(User user) {

        System.out.println("Preparing welcome email...");

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(user.getEmail());
        message.setSubject("Welcome to Our Application");
        message.setText(
                "Hello " + user.getName() + ",\n\n" +
                        "Your account has been created successfully.\n" +
                        "Username: " + user.getUsername() + "\n\n" +
                        "Thank you for registering with us!"
        );

        mailSender.send(message);

        System.out.println("Welcome email sent successfully!");
    }
}
