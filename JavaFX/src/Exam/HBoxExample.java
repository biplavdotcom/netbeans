/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package Exam;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class HBoxExample extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Create an HBox with spacing of 15px between children
        HBox hbox = new HBox(15);

        // Add some buttons
        Button btn1 = new Button("Button 1");
        Button btn2 = new Button("Button 2");
        Button btn3 = new Button("Button 3");

        hbox.getChildren().addAll(btn1, btn2, btn3);

        // Create a scene
        Scene scene = new Scene(hbox, 300, 100);

        // Set up the stage
        primaryStage.setTitle("JavaFX HBox Example");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // svm
    public static void main(String[] args) {
        launch(args);
    }
}

