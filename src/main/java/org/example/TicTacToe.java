package org.example;

import java.util.Random;

public class TicTacToe {

    public static void main(String[] args) {

        // Step 1: Create Random object
        Random random = new Random();

        // Step 2: Generate random number (0 or 1)
        int toss = random.nextInt(2);

        // Step 3: Declare game state variables
        char player1Symbol;
        char player2Symbol;
        int currentPlayer;

        // Step 4: Conditional logic for assigning roles
        if (toss == 0) {
            currentPlayer = 1;
            player1Symbol = 'X';
            player2Symbol = 'O';
        } else {
            currentPlayer = 2;
            player1Symbol = 'O';
            player2Symbol = 'X';
        }

        // Step 5: Display results
        System.out.println("Toss Result: Player " + currentPlayer + " starts!");

        System.out.println("Player 1 Symbol: " + player1Symbol);
        System.out.println("Player 2 Symbol: " + player2Symbol);

        System.out.println("Current Player: Player " + currentPlayer +
                " (" + (currentPlayer == 1 ? player1Symbol : player2Symbol) + ")");
    }
}