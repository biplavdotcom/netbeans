/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labworkpart4;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class HBoxDemo extends Application {
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("HBox Demo");

        HBox hbox = new HBox(15); // spacing 15
        hbox.setPadding(new Insets(10));
        hbox.getChildren().addAll(
            new Button("Button 1"),
            new Button("Button 2"),
            new Button("Button 3")
        );

        Scene scene = new Scene(hbox, 300, 100);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
