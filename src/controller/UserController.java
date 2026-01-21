package controller;

import model.entity.User;
import view.IView;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * User Controller - manages user registration, login, and profile operations.
 * Part of Controller layer - orchestrates user business logic.
 * Demonstrates Single Responsibility Principle (SRP).
 */
public class UserController {
    private IView view;
    private Map<String, User> users;
    private User currentUser;

    public UserController(IView view) {
        this.view = view;
        this.users = new HashMap<>();
        initializeSampleUsers();
    }

    private void initializeSampleUsers() {
        User sampleUser = new User(
            "USR-001",
            "John Doe",
            "john@example.com",
            "password123",
            "+1234567890"
        );
        users.put(sampleUser.getEmail(), sampleUser);
    }

    public User registerUser(String name, String email, String password, String phone) {
        if (users.containsKey(email)) {
            view.displayError("User with email " + email + " already exists.");
            return null;
        }

        if (name == null || name.trim().isEmpty()) {
            view.displayError("Name cannot be empty.");
            return null;
        }

        if (email == null || !email.contains("@")) {
            view.displayError("Invalid email address.");
            return null;
        }

        if (password == null || password.length() < 6) {
            view.displayError("Password must be at least 6 characters long.");
            return null;
        }

        String userId = "USR-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        User user = new User(userId, name, email, password, phone);
        users.put(email, user);

        view.displaySuccess("User registered successfully! User ID: " + userId);
        return user;
    }

    public User login(String email, String password) {
        User user = users.get(email);

        if (user == null) {
            view.displayError("User not found with email: " + email);
            return null;
        }

        if (!user.getPassword().equals(password)) {
            view.displayError("Incorrect password.");
            return null;
        }

        currentUser = user;
        view.displaySuccess("Login successful! Welcome, " + user.getName());
        return user;
    }

    public void logout() {
        if (currentUser != null) {
            view.displayMessage("Goodbye, " + currentUser.getName() + "!");
            currentUser = null;
        }
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean updateProfile(String userId, String name, String phone) {
        if (currentUser == null || !currentUser.getUserId().equals(userId)) {
            view.displayError("You must be logged in to update your profile.");
            return false;
        }

        if (name != null && !name.trim().isEmpty()) {
            currentUser.setName(name);
        }

        if (phone != null && !phone.trim().isEmpty()) {
            currentUser.setPhone(phone);
        }

        view.displaySuccess("Profile updated successfully!");
        return true;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }
}
