import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class GUIDemo extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Label
        Label label = new Label("Enter your name:");

        // TextField
        TextField textField = new TextField("khemsu");

        // RadioButtons with ToggleGroup
        RadioButton rb1 = new RadioButton("Option 1");
        RadioButton rb2 = new RadioButton("Option 2");

        ToggleGroup group = new ToggleGroup();
        rb1.setToggleGroup(group);
        rb2.setToggleGroup(group);

        // Checkbox
        CheckBox male = new CheckBox("Male");
        CheckBox female = new CheckBox("Female");

        // Hyperlink
        Hyperlink link = new Hyperlink("Visit OpenAI");
        link.setOnAction(e -> {
            // Open a web page in default browser
            getHostServices().showDocument("https://www.openai.com");
        });

        // Layout container
        VBox vbox = new VBox(10); // spacing = 10
        vbox.getChildren().addAll(label, textField, rb1, rb2, male, female, link);

        Scene scene = new Scene(vbox, 300, 250);

        primaryStage.setTitle("JavaFX Form Example");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
