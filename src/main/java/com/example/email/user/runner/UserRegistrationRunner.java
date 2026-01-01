package com.example.email.user.runner;

import com.example.email.user.model.User;
import com.example.email.user.service.MailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class UserRegistrationRunner implements CommandLineRunner {

    @Autowired
    private MailService mailService;

    @Override
    public void run(String... args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("======================");
        System.out.println("Application started...");

        System.out.print("Enter User ID: ");
        Long id = sc.nextLong();
        sc.nextLine(); // buffer clear

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        User user = new User(id, name, email, username);

        System.out.println("Registering new user: " + name);
        System.out.println("Sending email to: " + email);

        mailService.sendWelcomeMail(user);
    }
}
