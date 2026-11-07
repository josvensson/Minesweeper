package com.example.minesweeper;

public class Square {
    //Attributer
    private int row;
    private int col;
    private int nearbyMines;
    private boolean mine;
    private boolean flagged;
    private boolean revealed;

    //Konstruktor, Tar enbart row och col då det är dom enda som ska veta sitt intiala värde
    public Square(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }
//public void toggleFlag(){
    // PSEUDOKOD
    //	IF rutan inte är öppnad
    //
    //	byt flaggad från true till false
    //	eller false till true
    //
    //	END IF}
}
