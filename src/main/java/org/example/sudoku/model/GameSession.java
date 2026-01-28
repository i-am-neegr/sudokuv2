package org.example.sudoku.model;

import lombok.Data;
import org.example.sudoku.service.SudokuGenerator;

@Data
public class GameSession {
    private String id;
    private int[][] puzzle; // Initial puzzle with blanks
    private int[][] currentBoard; // Shared state, updated by players
    private SudokuGenerator.Difficulty difficulty;

    public GameSession(String id, int[][] puzzle, SudokuGenerator.Difficulty difficulty) {
        this.id = id;
        this.puzzle = puzzle;
        this.currentBoard = copyBoard(puzzle); // Start with puzzle
        this.difficulty = difficulty;
    }

    private int[][] copyBoard(int[][] src) {
        int[][] copy = new int[9][9];
        for (int i = 0; i < 9; i++) {
            System.arraycopy(src[i], 0, copy[i], 0, 9);
        }
        return copy;
    }
}
