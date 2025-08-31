/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labworkpart4;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class VBoxDemo extends Application {
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("VBox Demo");

        VBox vbox = new VBox(10); // spacing 10
        vbox.setPadding(new Insets(10));

        vbox.getChildren().addAll(
            new Label("Label 1"),
            new Label("Label 2"),
            new Label("Label 3")
        );

        Scene scene = new Scene(vbox, 200, 150);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
