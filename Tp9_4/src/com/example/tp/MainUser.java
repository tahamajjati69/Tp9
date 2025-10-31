package com.example.tp;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class MainUser {
    public static void main(String[] args) {
        User[] users = {
            new User("Alice", 30),
            new User("", 25),
            new User("Bob", 16)
        };

        for (User u : users) {
            try {
                u.validate();
                System.out.println("Utilisateur validé : " + u);
            } catch (InvalidUserException e) {
                try (FileWriter fw = new FileWriter("error.log", true)) {
                    fw.write(LocalDateTime.now() + " - Validation échouée : " 
                             + e.getMessage() + System.lineSeparator());
                } catch (IOException ioEx) {
                    System.err.println("Erreur lors de la journalisation : " + ioEx.getMessage());
                }
            }
        }
    }
}
