package com.day4proj1phase2;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Basic unit tests for the application.
 */
public class AppTest {
    
    @Test
    public void testUserCreation() {
        User user = new User("test_user", 20);
        assertEquals("test_user", user.getUsername());
        assertEquals(20, user.getAge());
    }

    @Test
    public void testUserToString() {
        User user = new User("alice", 22);
        assertTrue(user.toString().contains("alice"));
        assertTrue(user.toString().contains("22"));
    }
}
