package com.example.minesweeper;

import java.util.Random;

public class Board {
    private int rows = 8;
    private int cols = 8;
    private int mineCount = 9;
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

    //random(rows) istället för siffra föra tt göra den dynamisk!
    public void placeMines() {
        Random random = new Random();
        int placedMines = 0;

        while (placedMines < mineCount) {
            int row = random.nextInt(rows);
            int col = random.nextInt(cols);
            Square square = getSquare(row, col);
            if (!square.isMine()) {
                square.setMine();
                placedMines++;

            }


        }
    }
}
    /*public void printBoard() {
        System.out.print("(" + squares[row][col].getRow() + "," + squares[row][col].getCol() + ")");

    }*/


