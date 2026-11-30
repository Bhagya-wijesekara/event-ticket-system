package com.sliit.event_ticket_system.service;

import com.sliit.event_ticket_system.model.*;
import com.sliit.event_ticket_system.util.FileHandler;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class UserService {
    private static final String FILE_NAME = "users.txt";

    // Aluth user kenek register kirima (Create)
    public boolean registerUser(String name, String email, String password, String role) {
        if (findUserByEmail(email) != null) {
            return false; // Email eka kalin register wela nam false return karanawa
        }

        String userId = "USR-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        User newUser;

        switch (role.toUpperCase()) {
            case "ORGANIZER":
                newUser = new Organizer(userId, name, email, password);
                break;
            case "ADMIN":
                newUser = new Admin(userId, name, email, password);
                break;
            default:
                newUser = new Customer(userId, name, email, password);
                break;
        }

        FileHandler.appendToFile(FILE_NAME, newUser.toFileString());
        return true;
    }

    // Login check kirima (Read)
    public User loginUser(String email, String password) {
        List<User> users = getAllUsers();
        for (User user : users) {
            if (user.getEmail().equalsIgnoreCase(email) && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }

    // Okkoma users la file eken ganimata (Read All)
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        List<String> lines = FileHandler.readFromFile(FILE_NAME);

        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length == 5) {
                String id = parts[0];
                String name = parts[1];
                String email = parts[2];
                String password = parts[3];
                String role = parts[4];

                switch (role) {
                    case "ORGANIZER":
                        users.add(new Organizer(id, name, email, password));
                        break;
                    case "ADMIN":
                        users.add(new Admin(id, name, email, password));
                        break;
                    default:
                        users.add(new Customer(id, name, email, password));
                        break;
                }
            }
        }
        return users;
    }

    public User findUserByEmail(String email) {
        for (User user : getAllUsers()) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                return user;
            }
        }
        return null;
    }

    // User kenek delete kirima (Delete - Admin sadaha)
    public void deleteUser(String userId) {
        List<User> users = getAllUsers();
        List<String> updatedLines = new ArrayList<>();
        for (User user : users) {
            if (!user.getUserId().equals(userId)) {
                updatedLines.add(user.toFileString());
            }
        }
        FileHandler.overwriteFile(FILE_NAME, updatedLines);
    }
}