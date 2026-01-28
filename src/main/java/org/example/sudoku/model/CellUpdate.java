package org.example.sudoku.model;

import lombok.Data;

@Data
public class CellUpdate {
    private int row;
    private int col;
    private int value;
}