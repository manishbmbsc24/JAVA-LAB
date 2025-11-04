import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Lab12_StudentForm extends Application {
    @Override
    public void start(Stage stage) {
        Label nameLbl = new Label("Name:");
        TextField nameField = new TextField();
        Label marksLbl = new Label("Marks:");
        TextField marksField = new TextField();
        Button submitBtn = new Button("Submit");
        Label output = new Label();

        submitBtn.setOnAction(e -> {
            String name = nameField.getText();
            String marks = marksField.getText();
            output.setText("Student: " + name + " | Marks: " + marks);
        });

        VBox root = new VBox(10, nameLbl, nameField, marksLbl, marksField, submitBtn, output);
        root.setStyle("-fx-padding: 20; -fx-font-size: 14;");
        Scene scene = new Scene(root, 300, 250);
        stage.setScene(scene);
        stage.setTitle("Student Record Form");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
