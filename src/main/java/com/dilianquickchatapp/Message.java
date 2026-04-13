 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dilianquickchatapp;

public class Message {

    String messageID;
    String sender;
    String recipient;
    String messageText;
    int messageNumber;

    public Message(String sender, String recipient, String messageText, int messageNumber) {

        this.sender = sender;
        this.recipient = recipient;
        this.messageText = messageText;
        this.messageNumber = messageNumber;

        messageID = "MSG" + messageNumber;
    }

    public boolean checkMessageLength() {

        if (messageText.length() <= 250) {
            return true;
        }

        return false;
    }

    public boolean checkRecipientCell() {

        if (recipient.matches("^\\+27[0-9]{9}$")) {
            return true;
        }

        return false;
    }

    public String sentMessage(String option) {

        if (option.equalsIgnoreCase("send")) {
            return "Message successfully sent.";
        }

        if (option.equalsIgnoreCase("discard")) {
            return "Message discarded.";
        }

        if (option.equalsIgnoreCase("store")) {
            return "Message stored to send later.";
        }

        return "Invalid option.";
    }

    public String printMessage() {

        return "Message ID: " + messageID +
               "\nSender: " + sender +
               "\nRecipient: " + recipient +
               "\nMessage: " + messageText;
    }
}