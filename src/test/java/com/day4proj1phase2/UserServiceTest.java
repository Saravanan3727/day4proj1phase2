package com.day4proj1phase2;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for UserService class.
 */
public class UserServiceTest {
    private UserService userService = new UserService();

    @Test
    public void testValidUserRegistration() throws InvalidAgeException {
        User user = new User("john_doe", 25);
        // Should not throw exception
        userService.registerUser(user);
    }

    @Test
    public void testExactMinimumAge() throws InvalidAgeException {
        User user = new User("jane_doe", 18);
        // Should not throw exception at age 18
        userService.registerUser(user);
    }

    @Test(expected = InvalidAgeException.class)
    public void testUnderageUserRejection() throws InvalidAgeException {
        User user = new User("young_user", 17);
        userService.registerUser(user);
    }

    @Test(expected = InvalidAgeException.class)
    public void testZeroAge() throws InvalidAgeException {
        User user = new User("zero_age", 0);
        userService.registerUser(user);
    }
}
