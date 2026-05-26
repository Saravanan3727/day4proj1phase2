package com.day4proj1phase2;

/**
 * Service class for user-related operations.
 */
public class UserService {
    private static final int MINIMUM_AGE = 18;

    /**
     * Registers a user after validating their age.
     * 
     * @param user the user to register
     * @throws InvalidAgeException if age is less than 18
     */
    public void registerUser(User user) throws InvalidAgeException {
        if (user.getAge() < MINIMUM_AGE) {
            throw new InvalidAgeException(
                "User " + user.getUsername() + " is underage. Age must be at least " + MINIMUM_AGE + "."
            );
        }
        System.out.println("✓ User registered successfully: " + user.getUsername() + " (Age: " + user.getAge() + ")");
    }
}
