package com.inventory.service;

import com.inventory.model.User;
import com.inventory.data.DataStore;
import java.util.HashMap;
import java.util.Map;

public class AuthService {

    private static Map<String, Integer> failedAttempts = new HashMap<>();
    private static final int MAX_ATTEMPTS = 3;

    public static User login(String username, String password) {
        if (isUserLocked(username)) {
            System.out.println("This account is locked! Contact the manager.");
            return null;
        }

        for (User u : DataStore.users) {
            if (u.getUsername().equals(username)) {
                if (u.getPassword().equals(password)) {
                    resetAttempts(username);
                    System.out.println(" hello " + u.getUsername() + "!");
                    return u;
                } else {
                    incrementFailedAttempts(username);
                    int remaining = MAX_ATTEMPTS - failedAttempts.getOrDefault(username, 0);
                    System.out.println("Incorrect password. (Your password is missing.)" + remaining + " Attempts.");

                    if (getAttempts(username) >= MAX_ATTEMPTS) {
                        System.out.println("The account was locked due to too many failed attempts.");
                    }
                    return null;
                }
            }
        }

        System.out.println("user not found");
        return null;
    }

    private static boolean isUserLocked(String username) {
        return getAttempts(username) >= MAX_ATTEMPTS;
    }

    private static void incrementFailedAttempts(String username) {
        int attempts = failedAttempts.getOrDefault(username, 0);
        failedAttempts.put(username, attempts + 1);
    }

    private static int getAttempts(String username) {
        return failedAttempts.getOrDefault(username, 0);
    }

    private static void resetAttempts(String username) {
        failedAttempts.put(username, 0);
    }

    public static boolean unlockUser(String username) {
        for (User u : DataStore.users) {
            if (u.getUsername().equals(username)) {
                resetAttempts(username);
                System.out.println("acount unlocked successfully:" + username);
                return true;
            }
        }
        System.out.println("user not found");
        return false;
    }

    public boolean addUser(String username, String password, String role) {
        for (User u : DataStore.users) {
            if (u.getUsername().equals(username)) {
                System.out.println("This name already exists");
                return false;
            }
        }

        if (!role.equals("admin") && !role.equals("employee") && !role.equals("viewer")) {
            System.out.println("The validity is incorrect. Use: admin, employee, viewer");
            return false;
        }

        User newUser = new User(username, password, role);
        DataStore.users.add(newUser);
        System.out.println(" user added successfully: " + username);
        return true;
    }

    public void displayAllUsers() {
        if (DataStore.users.isEmpty()) {
            System.out.println("not user yet");
            return;
        }
        System.out.println("\n========== All Users ===========");
        for (User u : DataStore.users) {
            System.out.println(u);
        }
        System.out.println("======================================");
    }

    public boolean deleteUser(int id) {
        for (User u : DataStore.users) {
            if (u.getId() == id) {
                DataStore.users.remove(u);
                System.out.println("user deleted successfully");
                return true;
            }
        }
        System.out.println("user not found");
        return false;
    }
}