package me.devbigode.sendingemail.controller;

import me.devbigode.sendingemail.model.User;
import me.devbigode.sendingemail.service.EmailService;
import me.devbigode.sendingemail.service.JsonService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Component
public class SenderController implements CommandLineRunner {

    private final JsonService jsonService;
    private final EmailService emailService;

    SenderController(JsonService jsonService, EmailService emailService){
        this.jsonService = jsonService;
        this.emailService = emailService;
    }

    @Override
    public void run(String... args) throws IOException {
        List<User> userList = jsonService.readUsers("users.json");

        for (User user : userList){
            String body = String.format(
                    "Olá, %s %s!%n%n", user.getFirstname(), user.getLastname()
            );

            emailService.sendEmail(user.getEmail(), "Assunto da mensagem", body);
        }
    }
}
