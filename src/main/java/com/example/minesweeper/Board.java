package com.example.minesweeper;

public class Board {
    private int rows = 8;
    private int cols = 8;
    private Square[][] squares;


    public Board() {
        squares = new Square[rows][cols];

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                squares[row][col] = new Square(row, col);
            }
            System.out.println();
        }
    }

    public Square getSquare(int row, int col) {
        return squares[row][col];
    }
    /*public void printBoard() {
        System.out.print("(" + squares[row][col].getRow() + "," + squares[row][col].getCol() + ")");

    }*/

}
