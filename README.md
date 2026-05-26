# Day 4 Project 1 Phase 2: Exception Handling with Input & Logging

## Overview
This project extends the Day 4 Phase 1 project by adding dynamic user input handling, exception logging, and multi-user registration functionality.

## Features
✅ **Dynamic User Input** - Prompts users to enter username and age
✅ **Input Validation** - Validates that age >= 18 years
✅ **Exception Handling** - Custom `InvalidAgeException` for age validation
✅ **Error Logging** - Logs all exceptions to `error.log` with timestamps
✅ **Loop Processing** - Allows multiple user registrations in a loop
✅ **Graceful Exit** - Type "exit" as username to quit the program

## Project Structure
```
day4proj1phase2/
├── src/
│   ├── main/
│   │   └── java/com/day4proj1phase2/
│   │       ├── App.java                 # Main application with user loop
│   │       ├── User.java                # User model class
│   │       ├── UserService.java         # User registration service
│   │       ├── InvalidAgeException.java  # Custom exception
│   │       └── ExceptionLogger.java      # Error logging utility
│   └── test/
│       └── java/com/day4proj1phase2/
│           ├── AppTest.java             # Basic unit tests
│           └── UserServiceTest.java     # Service validation tests
├── pom.xml                               # Maven configuration
├── error.log                             # Generated error log file
└── README.md                             # This file
```

## Class Descriptions

### User.java
- Model class representing a user with `username` and `age` properties
- Includes getter/setter methods and `toString()` implementation

### InvalidAgeException.java
- Custom exception extending `Exception`
- Thrown when user age is less than 18

### UserService.java
- Service layer for user registration
- `registerUser(User)` method validates age and throws `InvalidAgeException` if invalid
- Minimum age requirement: 18 years

### ExceptionLogger.java
- Utility class for logging exceptions to file
- `logException(Exception)` method writes to `error.log`
- Includes timestamp in format: `yyyy-MM-dd HH:mm:ss`
- Uses `BufferedWriter` with append mode

### App.java
- Main application class
- User input loop with `Scanner`
- Handles multiple user registrations
- Catches and logs all exceptions
- Exit condition: username = "exit"

## Running the Application

### Prerequisites
- Java 11+
- Maven 3.6+

### Build
```bash
mvn clean compile
```

### Run Tests
```bash
mvn test
```

### Run Application
```bash
mvn clean compile
java -cp target/classes com.day4proj1phase2.App
```

## Sample Execution

```
======================================
  User Registration System - Phase 2
======================================
Enter 'exit' as username to quit.
======================================

Enter username (or 'exit' to quit): Alice
Enter age: 25
✓ User registered successfully: Alice (Age: 25)

Enter username (or 'exit' to quit): Bob
Enter age: 17
✗ User Bob is underage. Age must be at least 18.
✗ Error logged: User Bob is underage. Age must be at least 18.

Enter username (or 'exit' to quit): Charlie
Enter age: 30
✓ User registered successfully: Charlie (Age: 30)

Enter username (or 'exit' to quit): exit

======================================
Program terminated. Total users: 2
======================================
```

## Error Log Output (`error.log`)
```
[2026-05-26 14:29:18] InvalidAgeException: User Bob is underage. Age must be at least 18.
```

## Test Results
- **Total Tests**: 6
- **Failures**: 0
- **Errors**: 0

### Test Cases
- ✓ Valid user registration (age >= 18)
- ✓ Minimum age boundary (age == 18)
- ✓ Underage user rejection (age < 18)
- ✓ Zero age validation
- ✓ User creation and property access
- ✓ User string representation

## Key Concepts Covered
1. **Custom Exceptions** - Creating and throwing domain-specific exceptions
2. **File I/O** - Using `BufferedWriter` and `FileWriter` for logging
3. **Input Handling** - Processing user input with `Scanner`
4. **Timestamps** - Using `LocalDateTime` for timestamped logging
5. **Try-Catch-Finally** - Exception handling in loops
6. **Service Layer Pattern** - Separating business logic from presentation
7. **Unit Testing** - JUnit test cases for validation

## Notes
- The `error.log` file is created automatically in the project root directory
- All exceptions are logged regardless of whether they are caught in the UI
- Age validation is performed in the service layer for better separation of concerns
- The application supports multiple runs; each execution appends to `error.log`

## Commit Message
```
feat: Day4 Phase2 – User input and exception logging
```

## Author
Developed as part of Day 4 learning curriculum.
