package com.example.minesweeper;

public class Square {
    //Attributer
    private final int row;
    private final int col;
    private int nearbyMines;
    private boolean mine;
    private boolean flagged;
    private boolean revealed;

    //Konstruktor, Tar enbart row och col då det är dom enda som ska veta sitt intiala värde
    public Square(int row, int col) {
        this.row = row;
        this.col = col;
    }

    //GETTERS
    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public int getNearbyMines() {
        return nearbyMines;
    }

    public boolean isMine() {
        return mine;
    }

    public boolean isFlagged() {
        return flagged;
    }

    public boolean isRevealed() {
        return revealed;
    }

    public void setFlagged(boolean flagged) {
        this.flagged = flagged;
    }

    public void setRevealed(boolean revealed) {
        this.revealed = revealed;
    }

    public void setMine() {
        mine = true;
    }

    public void setNearbyMines(int nearbyMines) {
        this.nearbyMines = nearbyMines;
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
