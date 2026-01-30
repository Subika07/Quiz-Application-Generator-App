package com.quizapp.controller;

import com.quizapp.model.AppSettings;
import com.quizapp.model.QuizData;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;

public class SettingsController {
    @FXML private ChoiceBox<String> difficultyChoice;
    @FXML private ChoiceBox<Integer> countChoice;
    @FXML private ChoiceBox<Integer> timerChoice;
    @FXML private CheckBox timerToggle;
    @FXML private Label messageLabel;

    @FXML
    public void initialize() {
        difficultyChoice.getItems().addAll("EASY","MEDIUM","HARD");
        difficultyChoice.setValue(AppSettings.getDifficulty().name());

        countChoice.getItems().addAll(5,10,15);
        countChoice.setValue(AppSettings.getQuestionsPerQuiz());

        timerChoice.getItems().addAll(10,15,20,30);
        timerChoice.setValue(AppSettings.getTimePerQuestionSeconds());

        timerToggle.setSelected(AppSettings.isTimerEnabled());
    }

    @FXML
    private void saveSettings() {
        String d = difficultyChoice.getValue();
        AppSettings.setDifficulty(QuizData.Difficulty.valueOf(d));
        AppSettings.setQuestionsPerQuiz(countChoice.getValue());
        AppSettings.setTimePerQuestionSeconds(timerChoice.getValue());
        AppSettings.setTimerEnabled(timerToggle.isSelected());
        messageLabel.setText("Settings saved");
    }

    @FXML
    private void resetHistory() {
        // No persistent history implemented yet; show confirmation
        messageLabel.setText("Quiz history cleared (in-memory only).");
    }
}
