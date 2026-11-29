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
import javafx.geometry.Insets;

public class MineSweeperApp extends Application {

    //==========================
    // FÄRGSTILAR
    //==========================
    private static final String HIDDEN_STYLE = "-fx-background-color: #2a1466;" + "-fx-background-radius: 10;" + "-fx-border-radius: 10;" + "-fx-border-color: #ff2bd6;" + "-fx-border-width: 1.5;" + "-fx-effect: dropshadow(gaussian, #ff2bd6, 8, 0.3, 0, 0);";
    private static final String REVEALED_STYLE = "-fx-background-color: #0f0b2e;" + "-fx-background-radius: 10;" + "-fx-border-radius: 10;" + "-fx-border-color: #32286e;" + "-fx-border-width: 0.75;";
    private static final String MINE_STYLE = "-fx-background-color: #ff3b4d;" + "-fx-background-radius: 10;" + "-fx-border-radius: 10;" + "-fx-border-color: #ffffff;" + "-fx-border-width: 1;";
    private static final String[] NUMBER_COLORS = {"", "#38f0ff", "#39ff88", "#fff23a", "#ff9f1c", "#ff2bd6", "#ff3b4d", "#b388ff", "#ffffff"};
    //==========================
    // FÄLT
    //==========================
    private final GridPane gridPane = new GridPane();
    private Board board = new Board();
    private Button[][] buttons = new Button[8][8];
    private boolean firstClick = true;

    //==========================
    // STARTMETODEN
    //==========================
    @Override
    public void start(Stage stage) {
        gridPane.setAlignment(Pos.CENTER);


        // Skapar antal minor remaining Label
        Label mineCounter = new Label();
        mineCounter.setText("Mines: " + board.getRemainingMines());
        mineCounter.setStyle("-fx-text-fill: #F4C95D; -fx-font-size: 20px; -fx-font-weight: bold;");

        // Startar ett nytt spel när man klickar på smiley knappen
        Button newGameButton = new Button("\uD83D\uDE00");
        newGameButton.setOnAction(event -> newGame(mineCounter));
        newGameButton.setStyle("-fx-background-color: #2a1466; -fx-text-fill: white; -fx-border-color: #ff2bd6; -fx-border-radius: 10; -fx-background-radius: 10; -fx-font-size: 18px;");

        VBox root = new VBox(newGameButton, mineCounter, gridPane);
        root.setAlignment(Pos.TOP_CENTER);
        root.setSpacing(10);
        root.setPadding(new Insets(100, 0, 0, 0));
        String bg = getClass().getResource("/com/example/minesweeper/background-dark.png").toExternalForm();
        root.setStyle("-fx-background-image: url('" + bg + "');" + "-fx-background-repeat: no-repeat;" + "-fx-background-position: center center;");

        // Skapar spelplanen
        createBoard(mineCounter);

        // Bilder
        Image icon = new Image(getClass().getResourceAsStream("/com/example/minesweeper/icon1.png"));
        // Scene - Allt inuti fönstret
        Scene scene = new Scene(root, 800, 600);

        // Stage - Fönstret - Inställningar
        // Setscene = Visa den här scenen i mitt fönster utan den har den inget innehåll
        stage.setScene(scene);
        stage.setTitle("MineSweeper");
        stage.setResizable(false);
        stage.getIcons().add(icon);
        stage.show();
    }


    //==========================
    // UPDATERA SPELPLANEN
    //==========================

    /**
     * Uppdaterar hela spelplanen i GUI utifrån spelplanens nuvarande tillstånd
     * visar flaggor, minor och antal angränsande minor för varje ruta
     */
    private void updateBoard(Board board, Button[][] buttons) {

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Square square = board.getSquare(row, col);
                Button button = buttons[row][col];

                // Flaggad ruta
                if (square.isFlagged()) {
                    button.setText("\u2691"); // FLAGGA
                    button.setStyle(HIDDEN_STYLE + "; -fx-text-fill: #E53935;" + " -fx-font-size: 14px;" + " -fx-font-weight: bold;" + " -fx-padding: 0;");
                    // Öppnad ruta
                } else if (square.isRevealed()) {
                    button.setStyle(REVEALED_STYLE);
                    // Visa mina
                    if (square.isMine()) {
                        button.setText("\uD83D\uDCA3");
                        button.setStyle(MINE_STYLE);
                    } else {
                        int mines = square.getNearbyMines();
                        // Tom ruta
                        if (mines == 0) {
                            button.setText("");
                            // Visa antal angränsande minor
                        } else {
                            button.setText(String.valueOf(mines));
                            button.setStyle(REVEALED_STYLE + "-fx-text-fill: " + NUMBER_COLORS[mines] + "; -fx-font-weight: bold; -fx-font-size: 16px;");
                        }
                    }
                    // Oöppnad ruta
                } else {
                    button.setText("");
                    button.setStyle(HIDDEN_STYLE);
                }
            }
        }
    }

    //==========================
    // SKAPA SPELPLAN
    //==========================

    /**
     * Skapar spelplanens knappar och kopplar dom
     * till motsvarande Squareobjekt
     */
    private void createBoard(Label mineCounter) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {

                Button button = new Button();
                //Kopplar knappen till samma pos som motsvarande square
                buttons[row][col] = button;

                Square square = board.getSquare(row, col);

                // Hanterar vänster - högerklick logik här. Primary = Vänster : Secondary = Höger
                button.setPrefSize(40, 40);
                button.setStyle(HIDDEN_STYLE);
                button.setOnMouseClicked(event -> {
                    if (board.isGameOver()) {
                        return;
                    }
                    //VÄNSTERKLICKVILLKOR
                    if (event.getButton() == MouseButton.PRIMARY) {
                        if (firstClick) {
                            board.placeMines(square.getRow(), square.getCol());
                            board.calculateNearbyMines();
                            firstClick = false;
                        }
                        board.reveal(square);
                        updateBoard(board, buttons);
                        //FÖRLUSTVILLKOR
                        if (board.isGameOver()) {
                            board.revealAllMines();
                            updateBoard(board, buttons);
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
                        if (!square.isRevealed()) {
                            square.setFlagged(!square.isFlagged());
                        }
                        mineCounter.setText("Mines: " + board.getRemainingMines());
                        updateBoard(board, buttons);

                    }
                });
                gridPane.add(button, col, row);
            }
        }
    }

    //==========================
    // NYTT SPEL
    //==========================
    private void newGame(Label mineCounter) {
        board = new Board();
        firstClick = true;


        gridPane.getChildren().clear();

        buttons = new Button[8][8];

        mineCounter.setText("Mines: " + board.getRemainingMines());
        createBoard(mineCounter);
    }
}


