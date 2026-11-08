package com.example.minesweeper;

public class Board {
    private int rows = 5;
    private int cols = 5;
    private Square[][] squares;

    public void printBoard() {

        squares = new Square[rows][cols];

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                squares[row][col] = new Square(row, col);
                System.out.print("(" + squares[row][col].getRow() + "," + squares[row][col].getCol() + ")");
            }
            System.out.println();
        }
    }
}
