/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package Exam;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class VBoxExample extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Create VBox with spacing of 10px
        VBox vbox = new VBox(10);
//        vbox.setPadding(new Insets(15)); // space around edges

        // Add some buttons
        Button btn1 = new Button("Button 1");
        Button btn2 = new Button("Button 2");
        Button btn3 = new Button("Button 3");

      vbox.getChildren().addAll(btn1, btn2, btn3);
//        VBox vbox = new VBox(10, btn1, btn2, btn3);
//        vbox.setPadding(new Insets(50)); // padding around edges
        

        // Create Scene
        Scene scene = new Scene(vbox, 200, 150);

        // Set Stage
        primaryStage.setTitle("JavaFX VBox Example");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // svm
    public static void main(String[] args) {
        launch(args);
    }
}
