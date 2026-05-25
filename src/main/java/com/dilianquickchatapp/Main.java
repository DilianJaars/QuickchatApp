/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.dilianquickchatapp;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== USER REGISTRATION ===");
        System.out.print("Enter first name: ");
        String firstName = input.nextLine();
        System.out.print("Enter last name: ");
        String lastName = input.nextLine();
        System.out.print("Enter username (must contain _ and be ≤5 chars): ");
        String username = input.nextLine();
        System.out.print("Enter password (8+ chars, capital, number, special): ");
        String password = input.nextLine();
        System.out.print("Enter cell phone (+27xxxxxxxxx): ");
        String cellphone = input.nextLine();

        Login login = new Login(firstName, lastName, username, password, cellphone);
        System.out.println(login.registerUser());

        if (!login.registerUser().equals("Registration successful.")) {
            System.out.println("Please fix registration errors and try again.");
            return;
        }

        System.out.println("\n=== LOGIN ===");
        System.out.print("Username: ");
        String loginUser = input.nextLine();
        System.out.print("Password: ");
        String loginPass = input.nextLine();
        System.out.println(login.returnLoginStatus(loginUser, loginPass));

        if (login.loginUser(loginUser, loginPass)) {
            System.out.println("\n=== SEND MESSAGE ===");
            System.out.print("Recipient phone (+27xxxxxxxxx): ");
            String recipient = input.nextLine();
            System.out.print("Message text (max 250 chars): ");
            String text = input.nextLine();

            Message msg = new Message(username, recipient, text, 1);

            if (!msg.checkMessageLength()) {
                int excess = text.length() - 250;
                System.out.println("Message exceeds 250 characters by " + excess + "; please reduce the size.");
                return;
            }
            if (!msg.checkRecipientCell()) {
                System.out.println("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.");
                return;
            }

            System.out.println("\n" + msg.printMessage());
            System.out.print("\nType action (send / discard / store): ");
            String option = input.nextLine();
            System.out.println(msg.sentMessage(option));
        }

        input.close();
    }
}