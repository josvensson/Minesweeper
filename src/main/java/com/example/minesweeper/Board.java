package com.example.minesweeper;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Board {
    private final int rows = 8;
    private final int cols = 8;
    private final int mineCount = 9;
    private boolean gameOver;
    private final Square[][] squares;

    public boolean isGameOver() {
        return gameOver;
    }

    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }

    public Board() {
        squares = new Square[rows][cols];

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                squares[row][col] = new Square(row, col);
            }
        }
    }

    public Square getSquare(int row, int col) {
        return squares[row][col];
    }

    //random(rows) istället för siffra för att göra den dynamisk!
    public void placeMines(int startRow, int startCol) {
        Random random = new Random();
        int placedMines = 0;

        while (placedMines < mineCount) {
            int row = random.nextInt(rows);
            int col = random.nextInt(cols);
            Square square = getSquare(row, col);

            if (row == startRow && col == startCol) {
                continue;
            }
            if (!square.isMine()) {
                square.setMine();
                placedMines++;

            }
        }
    }

    // Hämtar alla angränsande rutor till den angivna positionen
    // Metoden kontrollerar även att alla grannrutor ligger inne på planen och inte utanför
    // Rutan själv räknas inte med.
    public List<Square> getAdjacentSquares(int row, int col) {
        List<Square> adjacentSquares = new ArrayList<>();
        for (int rowOffset = -1; rowOffset <= 1; rowOffset++) {
            for (int colOffset = -1; colOffset <= 1; colOffset++) {
                if (rowOffset == 0 && colOffset == 0) {
                    continue;
                }

                int newRow = row + rowOffset;
                int newCol = col + colOffset;

                if (newRow >= 0 && newRow < rows && newCol >= 0 && newCol < cols) {
                    Square adjacentSquare = getSquare(newRow, newCol);
                    adjacentSquares.add(adjacentSquare);
                }
            }
        }
        return adjacentSquares;
    }

    // Sparar hur många minor som finns runt rutan
    public void calculateNearbyMines() {
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                Square square = getSquare(row, col);
                if (!square.isMine()) {
                    int count = 0;

                    for (Square adjacent : getAdjacentSquares(row, col)) {
                        if (adjacent.isMine()) {
                            count++;
                        }
                    }
                    square.setNearbyMines(count);
                }
            }
        }

    }

    /*** Öppnar en ruta på spelplanen
     *   Om rutan har 0 angränsande minor öppnas även grannrutorna rekursivt
     */
    public void reveal(Square square) {
        if (square.isRevealed() || square.isFlagged()) {
            return;
        }

        square.setRevealed(true);

        if (square.isMine()) {
            gameOver = true;
            return;
        }

        if (square.getNearbyMines() == 0) {
            List<Square> adjacentSquares = getAdjacentSquares(square.getRow(), square.getCol());
            for (Square adjacent : adjacentSquares) {
                reveal(adjacent);
            }
        }
    }

    public boolean hasWon() {
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                Square square = getSquare(row, col);
                if (!square.isMine() && !square.isRevealed()) {
                    return false;
                }
            }
        }
        return true;
    }

    public int getFlagCount() {
        int flagCount = 0;
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                Square square = getSquare(row, col);
                if (square.isFlagged()) {
                    flagCount++;

                }
            }
        }
        return flagCount;

    }

    public int getRemainingMines() {
        int remainingMines = mineCount - getFlagCount();
        if (remainingMines < 0) {
            return 0;
        }
        return remainingMines;
    }


    public void revealAllMines() {
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                Square square = getSquare(row, col);

                if (square.isMine()) {
                    square.setRevealed(true);
                }
            }
        }
    }
}





