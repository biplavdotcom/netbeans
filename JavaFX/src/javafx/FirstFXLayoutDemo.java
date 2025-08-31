/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package javafx;

import javafx.application.*;
import javafx.event.EventType;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.*;
import javafx.event.*;

public class FirstFXLayoutDemo extends Application{
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
      Button b1 = new Button("button1");
      Button b2 = new Button("button2");
      Button b3 = new Button("button3");
      Button b4 = new Button("button4");
      Label l1 = new Label("result");
      //example on flowpane: put the component from left to right
//      FlowPane fp = new FlowPane();
//      fp.setHgap(10);//horizontal gap (xcoordinate gap)
//      fp.setVgap(30);//vertical gap (y coordinate)
//      fp.getChildren().add(b1);
//      fp.getChildren().add(b2);
//      fp.getChildren().add(b3);
//      fp.getChildren().add(b4);
//      fp.getChildren().add(l1);

//grid pane: put component in term of row and  column
//GridPane gp = new GridPane();
//gp.add(b1, 0, 0);
//gp.add(b2, 1, 0);
//gp.add(b3,0,1);
//gp.add(b4,1,1);
//gp.add(l1,0,2);

//border pane
//put component in term of direction top, left, right, buttom and center
BorderPane bp = new BorderPane();
bp.setCenter(l1);
bp.setRight(b1);
bp.setLeft(b2);
bp.setTop(b3);
bp.setBottom(b4);
      b1.setOnAction(new EventHandler<ActionEvent>() {            
            @Override
            public void handle(ActionEvent event) {
                l1.setText("Button1 is pressed");
            }
        });
      //adding flowpane to window
      Scene sc = new Scene(bp,400,400);
      stage.setTitle("Layout Demo");
      stage.setScene(sc);
      stage.show();
      
    }
    
    
}