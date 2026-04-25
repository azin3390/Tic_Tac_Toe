package org.example;

import java.util.Random;

import java.util.Scanner;

public class TicTacToe {

    // Utility method to convert slot → row & column
    public static int[] convertSlotToIndex(int slot) {

        // Step 1: Convert to zero-based index
        int index = slot - 1;

        // Step 2: Calculate row and column
        int row = index / 3;
        int col = index % 3;

        // Step 3: Return as array
        return new int[]{row, col};
    }

    public static void main(String[] args) {

        int slot = 5; // example input

        int[] position = convertSlotToIndex(slot);

        System.out.println("Slot: " + slot);
        System.out.println("Row: " + position[0]);
        System.out.println("Column: " + position[1]);
    }
}