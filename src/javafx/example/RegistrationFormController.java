package javafx.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Window;

public class RegistrationFormController {

    @FXML
    private TextField nameField;

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button submitButton;

    @FXML
    protected void handleSubmitButtonAction(ActionEvent event) {

        Window owner = submitButton.getScene().getWindow();

        // Vérification du champ Full Name
        
        if (nameField.getText().isEmpty()) {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Form Error!");
            alert.setHeaderText(null);
            alert.setContentText("Please enter your name");
            alert.initOwner(owner);
            alert.show();
            return;
        }

        // Vérification du champ Email ID
        
        if (emailField.getText().isEmpty()) {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Form Error!");
            alert.setHeaderText(null);
            alert.setContentText("Please enter your email id");
            alert.initOwner(owner);
            alert.show();
            return;
        }

        // Vérification basique du format email
        
        if (!emailField.getText().contains("@") || !emailField.getText().contains(".")) {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Form Error!");
            alert.setHeaderText(null);
            alert.setContentText("Please enter a valid email address");
            alert.initOwner(owner);
            alert.show();
            return;
        }

        // Vérification du champ Password
        
        if (passwordField.getText().isEmpty()) {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Form Error!");
            alert.setHeaderText(null);
            alert.setContentText("Please enter your password");
            alert.initOwner(owner);
            alert.show();
            return;
        }

        // Si tous les champs sont remplis correctement → succès
        
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Registration Successful!");
        alert.setHeaderText(null);
        alert.setContentText("Welcome " + nameField.getText());
        alert.initOwner(owner);
        alert.show();
    }
}
