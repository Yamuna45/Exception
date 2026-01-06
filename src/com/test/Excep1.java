package com.test;

import java.util.Scanner;

public class Excep1 {
	// Custom Exception
    static class InvalidCredentialException extends Exception {
        public InvalidCredentialException(String message) {
            super(message);
        }
    }
 
    // Username Validation
    static void validateUsername(String username)
            throws InvalidCredentialException {
        String usernameRegex = "[A-Za-z0-9]{5,}";
 
        if (!username.matches(usernameRegex)) {
            throw new InvalidCredentialException(
                "Invalid Username! Must be at least 5 characters (letters & digits only).");
        }
    }
 
    // Password Validation
    static void validatePassword(String password)
            throws InvalidCredentialException {
 
        // Password: 1 upper, 1 lower, 1 digit, 1 special, min 8 chars
        String passwordRegex =
                "(?=.*[A-Z])" +
                "(?=.*[a-z])" +
                "(?=.*\\d)" +
                "(?=.*[@#$%!])" +
                ".{8,}";
 
        if (!password.matches(passwordRegex)) {
            throw new InvalidCredentialException(
                "Invalid Password! Must contain uppercase, lowercase, digit, special char & minimum 8 characters.");
        }
    }
 
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        try {
            System.out.print("Enter Username: ");
            String username = sc.nextLine();
 
            System.out.print("Enter Password: ");
            String password = sc.nextLine();
 
            validateUsername(username);
            validatePassword(password);
 
            System.out.println("Login Successful ✅");
 
        } catch (InvalidCredentialException e) {
            System.out.println("Error: " + e.getMessage());
 
        } finally {
            sc.close();
            System.out.println("Validation Process Completed");
        }
    }

}
