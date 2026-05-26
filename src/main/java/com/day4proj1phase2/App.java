package com.day4proj1phase2;

import java.util.Scanner;

/**
 * Main application class for Day 4 Project 1 Phase 2.
 * Handles dynamic user input, user registration, and exception logging.
 */
public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserService userService = new UserService();
        int userCount = 0;

        System.out.println("======================================");
        System.out.println("  User Registration System - Phase 2");
        System.out.println("======================================");
        System.out.println("Enter 'exit' as username to quit.");
        System.out.println("======================================\n");

        while (true) {
            try {
                // Prompt for username
                System.out.print("Enter username (or 'exit' to quit): ");
                String username = scanner.nextLine().trim();

                // Exit condition
                if (username.equalsIgnoreCase("exit")) {
                    System.out.println("\n======================================");
                    System.out.println("Program terminated. Total users: " + userCount);
                    System.out.println("======================================");
                    break;
                }

                // Validate username not empty
                if (username.isEmpty()) {
                    System.out.println("✗ Username cannot be empty. Please try again.\n");
                    continue;
                }

                // Prompt for age
                System.out.print("Enter age: ");
                String ageInput = scanner.nextLine().trim();
                int age;

                try {
                    age = Integer.parseInt(ageInput);
                } catch (NumberFormatException e) {
                    System.out.println("✗ Invalid age format. Age must be a number.\n");
                    ExceptionLogger.logException(e);
                    continue;
                }

                // Create user and register
                User user = new User(username, age);
                userService.registerUser(user);
                userCount++;
                System.out.println();

            } catch (InvalidAgeException e) {
                System.out.println("✗ " + e.getMessage());
                ExceptionLogger.logException(e);
                System.out.println();
            } catch (Exception e) {
                System.out.println("✗ An unexpected error occurred: " + e.getMessage());
                ExceptionLogger.logException(e);
                System.out.println();
            }
        }

        scanner.close();
    }
}
