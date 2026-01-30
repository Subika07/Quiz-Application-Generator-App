package com.quizapp.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;

public class DashboardController {
    @FXML private StackPane contentArea;

    @FXML
    private void startQuiz() {
        try {
            Parent p = FXMLLoader.load(getClass().getResource("/fxml/quiz.fxml"));
            javafx.stage.Stage stage = (javafx.stage.Stage) contentArea.getScene().getWindow();
            stage.getScene().setRoot(p);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void loadResults() {
        try {
            Parent p = FXMLLoader.load(getClass().getResource("/fxml/results.fxml"));
            contentArea.getChildren().clear();
            contentArea.getChildren().add(p);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void loadSettings() {
        try {
            Parent p = FXMLLoader.load(getClass().getResource("/fxml/settings.fxml"));
            contentArea.getChildren().clear();
            contentArea.getChildren().add(p);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void logout() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/fxml/login.fxml"));
            javafx.stage.Stage stage = (javafx.stage.Stage) contentArea.getScene().getWindow();
            stage.getScene().setRoot(root);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
