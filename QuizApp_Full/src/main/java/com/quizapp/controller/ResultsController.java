package com.quizapp.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;

public class ResultsController {

    @FXML private Label scoreLabel;
    @FXML private Label percentLabel;
    @FXML private Label timeLabel;
    @FXML private Label statMessage;

    @FXML
    public void initialize() {
        int score = QuizResultHolder.getLastScore();
        int total = QuizResultHolder.getLastTotal();
        long timeMs = QuizResultHolder.getLastTimeMs();
        String diff = QuizResultHolder.getLastDifficulty();

        double perc = total == 0 ? 0 : (score * 100.0 / total);
        scoreLabel.setText("Score: " + score + " / " + total);
        percentLabel.setText(String.format("Percentage: %.2f%%", perc));
        timeLabel.setText("Time taken: " + (timeMs/1000) + " seconds");
        statMessage.setText("Difficulty: " + diff + "    Status: " + (perc>=80? "Excellent": (perc>=50? "Good":"Try again")));
    }

    @FXML
    private void backToDashboard() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/fxml/dashboard.fxml"));
            javafx.stage.Stage stage = (javafx.stage.Stage) scoreLabel.getScene().getWindow();
            stage.getScene().setRoot(root);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void nextQuizSet() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/fxml/quiz.fxml"));
            javafx.stage.Stage stage = (javafx.stage.Stage) scoreLabel.getScene().getWindow();
            stage.getScene().setRoot(root);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
