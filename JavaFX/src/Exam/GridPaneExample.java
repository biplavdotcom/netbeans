/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package Exam;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class GridPaneExample extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Create GridPane
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setHgap(10); // horizontal gap
        grid.setVgap(10); // vertical gap

        // Add buttons in specific row/column positions
        grid.add(new Button("Button 1"), 0, 0); // col=0, row=0
        grid.add(new Button("Button 2"), 1, 0); // col=1, row=0
        grid.add(new Button("Button 3"), 0, 1); // col=0, row=1
        grid.add(new Button("Button 4"), 1, 1); // col=1, row=1
        grid.add(new Button("Button 5"), 2, 0); // col=2, row=0

        // Create Scene
        Scene scene = new Scene(grid, 300, 200);

        // Set Stage
        primaryStage.setTitle("JavaFX GridPane Example");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // svm
    public static void main(String[] args) {
        launch(args);
    }
}

