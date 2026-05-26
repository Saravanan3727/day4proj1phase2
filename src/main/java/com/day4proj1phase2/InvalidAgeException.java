package com.day4proj1phase2;

/**
 * Custom exception thrown when age validation fails.
 */
public class InvalidAgeException extends Exception {
    
    /**
     * Constructor with error message.
     * 
     * @param message the error message
     */
    public InvalidAgeException(String message) {
        super(message);
    }

    /**
     * Constructor with error message and cause.
     * 
     * @param message the error message
     * @param cause the cause of the exception
     */
    public InvalidAgeException(String message, Throwable cause) {
        super(message, cause);
    }
}
