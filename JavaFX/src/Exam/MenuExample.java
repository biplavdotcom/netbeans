/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exam;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class MenuExample extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Create MenuBar
        MenuBar menuBar = new MenuBar();

        // Create Menus
        Menu fileMenu = new Menu("File");
        Menu editMenu = new Menu("Edit");
        Menu helpMenu = new Menu("Help");

        // Create MenuItems for File Menu
        MenuItem newItem = new MenuItem("New");
        MenuItem openItem = new MenuItem("Open");
        MenuItem exitItem = new MenuItem("Exit");

        // Add menu items to File menu
        fileMenu.getItems().addAll(newItem, openItem, new SeparatorMenuItem(), exitItem);

        // Create MenuItems for Edit Menu
        MenuItem cutItem = new MenuItem("Cut");
        MenuItem copyItem = new MenuItem("Copy");
        MenuItem pasteItem = new MenuItem("Paste");

        editMenu.getItems().addAll(cutItem, copyItem, pasteItem);

        // Create MenuItems for Help Menu
        MenuItem aboutItem = new MenuItem("About");
        helpMenu.getItems().add(aboutItem);

        // Add Menus to MenuBar
        menuBar.getMenus().addAll(fileMenu, editMenu, helpMenu);

        // Layout
        BorderPane root = new BorderPane();
        root.setTop(menuBar);

        Scene scene = new Scene(root, 400, 300);

        primaryStage.setTitle("JavaFX Menu Example");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Add event handler for exit menu item
//        exitItem.setOnAction(e -> primaryStage.close());
//
//        // Example: About dialog
//        aboutItem.setOnAction(e -> {
//            Alert alert = new Alert(Alert.AlertType.INFORMATION);
//            alert.setTitle("About");
//            alert.setHeaderText(null);
//            alert.setContentText("This is a simple JavaFX menu example.");
//            alert.showAndWait();
//        });
    }

    public static void main(String[] args) {
        launch(args);
    }
}
