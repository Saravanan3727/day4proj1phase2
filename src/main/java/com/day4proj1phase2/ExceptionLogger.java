package com.day4proj1phase2;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utility class for logging exceptions to a file.
 */
public class ExceptionLogger {
    private static final String LOG_FILE = "error.log";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Logs an exception to the error.log file with timestamp.
     * 
     * @param exception the exception to log
     */
    public static void logException(Exception exception) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
            String timestamp = LocalDateTime.now().format(formatter);
            String logEntry = "[" + timestamp + "] " + exception.getClass().getSimpleName() + ": " + exception.getMessage();
            writer.write(logEntry);
            writer.newLine();
            System.out.println("✗ Error logged: " + exception.getMessage());
        } catch (IOException e) {
            System.err.println("Failed to write to log file: " + e.getMessage());
        }
    }
}
