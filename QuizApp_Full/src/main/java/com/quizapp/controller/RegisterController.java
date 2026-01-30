package com.quizapp.controller;

import com.quizapp.model.QuizData;
import com.quizapp.model.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class RegisterController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private Label messageLabel;

    @FXML
    private void onRegister() {
        String user = usernameField.getText().trim();
        String pass = passwordField.getText().trim();
        String confirm = confirmPasswordField.getText().trim();

        if (user.isEmpty() || pass.isEmpty() || confirm.isEmpty()) {
            messageLabel.setText("Please fill all fields");
            return;
        }

        if (!pass.equals(confirm)) {
            messageLabel.setText("Passwords do not match");
            return;
        }

        if (QuizData.findUser(user) != null) {
            messageLabel.setText("User already exists");
            return;
        }

        QuizData.addUser(new User(user, pass));

        try {
            Parent root = FXMLLoader.load(getClass().getResource("/fxml/login.fxml"));
            javafx.stage.Stage stage = (javafx.stage.Stage) usernameField.getScene().getWindow();
            stage.getScene().setRoot(root);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void goToLogin() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/fxml/login.fxml"));
            javafx.stage.Stage stage = (javafx.stage.Stage) usernameField.getScene().getWindow();
            stage.getScene().setRoot(root);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
