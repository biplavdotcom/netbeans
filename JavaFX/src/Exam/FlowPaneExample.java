/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exam;

import javafx.application.Application;
import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;

public class FlowPaneExample extends Application {

    @Override
    public void start(Stage primaryStage) {
        
//      FlowPane flowPane = new FlowPane(Orientation.VERTICAL);


        // Create a FlowPane with horizontal and vertical gap
        FlowPane flowPane = new FlowPane(15,5);
//        flowPane.setHgap(10); // horizontal gap between nodes
//        flowPane.setVgap(10); // vertical gap between nodes

        // Add some buttons to the FlowPane
//        for (int i = 1; i <= 8; i++) {
//            Button btn = new Button("Button " + i);
//            flowPane.getChildren().add(btn);
//        }

            flowPane.getChildren().addAll(
            new Button("Button 1"),
            new Button("Button 2"),
            new Button("Button 3"),
            new Button("Button 4")
        );

        // Create scene and set stage
        Scene scene = new Scene(flowPane, 300, 200);
        primaryStage.setTitle("JavaFX FlowPane Example");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

