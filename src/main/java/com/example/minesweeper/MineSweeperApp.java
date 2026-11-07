package com.example.minesweeper;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class MineSweeperApp extends Application {
    @Override
    public void start(Stage stage) {
        //GRIDPANE SKAPAR ETT RUTNÄT Layouten i själva scenen
        // 1. LAYOUTS
        GridPane gridPane = new GridPane();

        // 2. KOMPONENTER
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 5; col++) {
                Button button = new Button();
                button.setPrefSize(150, 150);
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
