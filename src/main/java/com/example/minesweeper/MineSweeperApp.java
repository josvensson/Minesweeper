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


        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {

                Square square = board.getSquare(row, col);

                Button button = new Button();


                //VISAR ALLA KORDINATER
                button.setPrefSize(40, 40);
                button.setStyle("-fx-background-radius: 10;" + "-fx-border-radius: 10;");
                button.setOnMouseClicked(event -> {
                    if (event.getButton() == MouseButton.PRIMARY) {
                        button.setText(String.valueOf(square.getNearbyMines()));
                    } else if (event.getButton() == MouseButton.SECONDARY) {
                        button.setText("\uD83D\uDEA9");
                    }
                });


                // BOMBTEST
                if (square.isMine()) {
                    button.setText("💣");
                } else {
                    button.setText(String.valueOf(square.getNearbyMines()));
                }

                gridPane.add(button, col, row);


            }
        }
        // 3. LÄGG TILL KOMPONENTER I LAYOUT.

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
}
