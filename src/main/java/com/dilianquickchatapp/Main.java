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

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        System.out.print("Enter cell phone (+27...): ");
        String cellphone = input.nextLine();

        Login login = new Login(firstName, lastName, username, password, cellphone);

        System.out.println(login.registerUser());

        System.out.println("\n=== LOGIN ===");

        System.out.print("Username: ");
        String loginUser = input.nextLine();

        System.out.print("Password: ");
        String loginPass = input.nextLine();

        System.out.println(login.returnLoginStatus(loginUser, loginPass));

        if (login.loginUser(loginUser, loginPass)) {

            System.out.println("\n=== SEND MESSAGE ===");

            System.out.print("Recipient phone: ");
            String recipient = input.nextLine();

            System.out.print("Message text: ");
            String text = input.nextLine();

            Message msg = new Message(username, recipient, text, 1);

            if (!msg.checkMessageLength()) {
                System.out.println("Message too long.");
                return;
            }

            if (!msg.checkRecipientCell()) {
                System.out.println("Invalid phone number.");
                return;
            }

            System.out.println(msg.printMessage());

            System.out.println("Type: send / discard / store");

            String option = input.nextLine();

            System.out.println(msg.sentMessage(option));
        }

    }
}