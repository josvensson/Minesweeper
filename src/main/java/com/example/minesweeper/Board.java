package com.example.minesweeper;

public class Board {
    private Square[][] squares;

    public void printBoard() {
        squares = new Square[5][5];

        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 5; col++) {
                squares[row][col] = new Square(row, col);
                System.out.print("(" + squares[row][col].getRow() + "," + squares[row][col].getCol() + ")");
            }
            System.out.println();
        }
    }
}
