package com.example.minesweeper;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.geometry.Pos;

public class MineSweeperApp extends Application {
    @Override
    public void start(Stage stage) {
        //GRIDPANE SKAPAR ETT RUTNÄT Layouten i själva scenen
        // 1. LAYOUTS
        GridPane gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);
        gridPane.setStyle("-fx-background-color: linear-gradient(to bottom, #B8F2E6, #FFF1B6);");

        // 2. KOMPONENTER
        Board board = new Board();
        board.placeMines();
        board.calculateNearbyMines();
        //Sparar alla knappar så att spelplanen kan uppdateras efter reveal() metod.
        Button[][] buttons = new Button[8][8];

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {

                Button button = new Button();
                //Kopplar knappen till samma pos som motsvarande square
                buttons[row][col] = button;

                Square square = board.getSquare(row, col);

                //BUTTON OCH KNAPP LOGIK HÄR
                button.setPrefSize(40, 40);
                button.setStyle("-fx-background-color: #FFF8DC;" + "-fx-background-radius: 10;" + "-fx-border-radius: 10;" + "-fx-border-color: black;" + "-fx-border-width: 0.5;");
                button.setOnMouseClicked(event -> {
                    if (event.getButton() == MouseButton.PRIMARY) {
                        board.reveal(square);
                        updateBoard(board, buttons);
                    } else if (event.getButton() == MouseButton.SECONDARY) {
                        button.setText("\uD83D\uDEA9");

                    }
                });
                gridPane.add(button, col, row);
            }
        }
        // 4. BILDER
        Image icon = new Image(getClass().getResourceAsStream("/com/example/minesweeper/icon1.png"));

        //Scene  är allt som finns i fönstret
        // 5. SCENE
        Scene scene = new Scene(gridPane, 600, 600);

        // 6. STAGE-INSTÄLLNINGAR
        //STAGE är själva fönstret
        //Setscene = Visa den här scenen i mitt fönster utan den har den inget innehåll
        stage.setScene(scene);
        stage.setTitle("MineSweeper");
        stage.setResizable(false);
        stage.getIcons().add(icon);

        // 7. VISA FÖNSTER
        stage.show();
    }

    //Uppdaterar hea spelplanen i GUI
    // metoden går igenom alla rutor och visar innehållet för dom rutor som har blivit revealade.
    private void updateBoard(Board board, Button[][] buttons) {

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Square square = board.getSquare(row, col);
                Button button = buttons[row][col];

                if (square.isRevealed()) {
                    button.setStyle("-fx-background-color: #E6D5B8 ;" + "-fx-background-radius: 10;" + "-fx-border-radius: 10;" + "-fx-border-color: black;" + "-fx-border-width: 0.5;" + "-fx-font-weight: bold;");

                    if (square.isMine()) {
                        button.setText("\uD83D\uDCA3");
                    } else {
                        int mines = square.getNearbyMines();

                        if (mines == 0) {
                            button.setText("");
                        } else {
                            button.setText(String.valueOf(mines));
                        }
                    }
                } else {
                    //ICKE REVEALAD RUTA
                    button.setStyle("-fx-background-color: #FFF8DC;" + "-fx-background-radius: 10;" + "-fx-border-radius: 10;" + "-fx-border-color: black;" + "-fx-border-width: 0.5;" + "-fx-font-weight: bold;");
                }
            }
        }
    }
}

