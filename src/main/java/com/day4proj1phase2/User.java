package com.day4proj1phase2;

/**
 * User model class representing a user with username and age.
 */
public class User {
    private String username;
    private int age;

    /**
     * Constructor to initialize User with username and age.
     * 
     * @param username the user's username
     * @param age the user's age
     */
    public User(String username, int age) {
        this.username = username;
        this.age = age;
    }

    /**
     * Gets the username.
     * 
     * @return the username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Sets the username.
     * 
     * @param username the username to set
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Gets the age.
     * 
     * @return the age
     */
    public int getAge() {
        return age;
    }

    /**
     * Sets the age.
     * 
     * @param age the age to set
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * Returns a string representation of the User.
     * 
     * @return user details as string
     */
    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", age=" + age +
                '}';
    }
}
