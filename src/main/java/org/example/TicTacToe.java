package org.example;

import java.util.Random;

import java.util.Scanner;

public class TicTacToe {


        // Method to validate the move
        public static boolean isValidMove(char[][] board, int row, int col) {

            // Step 1: Boundary check (0–2)
            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println("Invalid move: Out of bounds!");
                return false;
            }

            // Step 2: Check if cell is empty
            if (board[row][col] != '-') {
                System.out.println("Invalid move: Cell already occupied!");
                return false;
            }

            // Step 3: Valid move
            return true;
        }

        public static void main(String[] args) {

            // Sample board
            char[][] board = {
                    {'X', '-', '-'},
                    {'-', 'O', '-'},
                    {'-', '-', '-'}
            };

            int row = 1;
            int col = 1;

            // Validate move
            boolean result = isValidMove(board, row, col);

            System.out.println("Move valid? " + result);
        }
    }