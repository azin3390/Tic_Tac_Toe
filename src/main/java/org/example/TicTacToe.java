package org.example;

import java.util.Random;

import java.util.Scanner;

public class TicTacToe {

    // Method to get slot input from user
    public static int getUserSlot() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a slot number (1-9): ");
        int slot = scanner.nextInt();

        return slot; // return the entered value
    }

    public static void main(String[] args) {

        // Call method
        int userSlot = getUserSlot();

        // Display entered value (for testing)
        System.out.println("You entered slot: " + userSlot);
    }
}