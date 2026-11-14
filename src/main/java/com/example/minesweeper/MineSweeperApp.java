package com.example.minesweeper;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.geometry.Pos;

public class MineSweeperApp extends Application {
    private static final String HIDDEN_STYLE =
            "-fx-background-color: #FFB6D9;" +
                    "-fx-background-radius: 10;" +
                    "-fx-border-radius: 10;" +
                    "-fx-border-color: #FF4FA3;" +
                    "-fx-border-width: 0.5;";

    private static final String REVEALED_STYLE =
            "-fx-background-color: #FFF1B6;" +
                    "-fx-background-radius: 10;" +
                    "-fx-border-radius: 10;" +
                    "-fx-border-color: #D9C56A;" +
                    "-fx-border-width: 0.5;";

    @Override

    public void start(Stage stage) {
        //GRIDPANE SKAPAR ETT RUTNÄT Layouten i själva scenen
        // 1. LAYOUTS
        GridPane gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);


        // 2. KOMPONENTER
        Board board = new Board();
        board.placeMines();
        board.calculateNearbyMines();

        Label mineCounter = new Label();
        mineCounter.setText("Mines: " + board.getRemainingMines());

        VBox root = new VBox(mineCounter, gridPane);
        root.setAlignment(Pos.CENTER);
        root.setSpacing(10);
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #B8F2E6, #FFF1B6);");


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
                button.setStyle(HIDDEN_STYLE);
                button.setOnMouseClicked(event -> {
                    if (board.isGameOver()) {
                        return;
                    }
                    //VÄNSTERKLICKVILLKOR
                    if (event.getButton() == MouseButton.PRIMARY) {
                        board.reveal(square);
                        updateBoard(board, buttons);
                        //FÖRLUSTVILLKOR
                        if (board.isGameOver()) {
                            Alert alertLost = new Alert(Alert.AlertType.INFORMATION);
                            alertLost.setTitle("Game Over");
                            alertLost.setHeaderText(null);
                            alertLost.setContentText("You hit a mine!");
                            alertLost.showAndWait();
                        }
                        //VINSTVILLKOR - Lägger in gameover för att även avsluta spelet
                        else if (board.hasWon()) {
                            board.setGameOver(true);
                            Alert alertWon = new Alert(Alert.AlertType.INFORMATION);
                            alertWon.setTitle("Victory");
                            alertWon.setHeaderText(null);
                            alertWon.setContentText("You won!");
                            alertWon.showAndWait();
                        }
                        //HÖGERKLICKVILLKOR
                    } else if (event.getButton() == MouseButton.SECONDARY) {
                        square.setFlagged(!square.isFlagged());
                        mineCounter.setText("Mines: " + board.getRemainingMines());
                        updateBoard(board, buttons);

                    }
                });
                gridPane.add(button, col, row);
            }
        }
        // 4. BILDER
        Image icon = new Image(getClass().getResourceAsStream("/com/example/minesweeper/icon1.png"));

        //Scene  är allt som finns i fönstret
        // 5. SCENE
        Scene scene = new Scene(root, 600, 600);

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

                if (square.isFlagged()) {
                    button.setText("\uD83D\uDEA9");
                    button.setStyle(HIDDEN_STYLE);

                } else if (square.isRevealed()) {
                    button.setStyle(REVEALED_STYLE);
                    if (square.isMine()) {
                        button.setText("\uD83D\uDCA3");
                        button.setStyle("-fx-background-color: #FF6B6B;" +
                                "-fx-background-radius: 10;" +
                                "-fx-border-radius: 10;" +
                                "-fx-border-color: #CC4444;" +
                                "-fx-border-width: 0.5;");
                    } else {
                        int mines = square.getNearbyMines();

                        if (mines == 0) {
                            button.setText("");
                        } else {
                            button.setText(String.valueOf(mines));
                        }
                    }
                } else {
                    button.setText("");
                    //ICKE REVEALAD RUTA
                    button.setStyle(HIDDEN_STYLE);
                }
            }
        }
    }
}

