package org.example.sudoku.service;

import java.util.Random;

public class SudokuGenerator {
    private static final int SIZE = 9;
    private int[][] board = new int[SIZE][SIZE];
    private Random random = new Random();

    public int[][] generate(Difficulty difficulty) {
        fillBoard(); // Generate full solved board
        removeCells(difficulty); // Poke holes based on difficulty
        return board;
    }

    private boolean fillBoard() {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board[row][col] == 0) {
                    for (int num = 1; num <= SIZE; num++) {
                        if (isSafe(row, col, num)) {
                            board[row][col] = num;
                            if (fillBoard()) {
                                return true;
                            }
                            board[row][col] = 0;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private void removeCells(Difficulty difficulty) {
        int cellsToRemove = switch (difficulty) {
            case EASY -> random.nextInt(10) + 31; // 40-50 clues (81 - 31-41)
            case MEDIUM -> random.nextInt(10) + 41; // 30-40 clues
            case HARD -> random.nextInt(10) + 51; // 20-30 clues
        };

        while (cellsToRemove > 0) {
            int row = random.nextInt(SIZE);
            int col = random.nextInt(SIZE);
            if (board[row][col] != 0) {
                board[row][col] = 0;
                cellsToRemove--;
            }
        }
    }

    private boolean isSafe(int row, int col, int num) {
        // Check row, col, and 3x3 subgrid
        for (int i = 0; i < SIZE; i++) {
            if (board[row][i] == num || board[i][col] == num) return false;
        }
        int subRow = (row / 3) * 3;
        int subCol = (col / 3) * 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[subRow + i][subCol + j] == num) return false;
            }
        }
        return true;
    }

    public enum Difficulty {
        EASY, MEDIUM, HARD
    }
}
