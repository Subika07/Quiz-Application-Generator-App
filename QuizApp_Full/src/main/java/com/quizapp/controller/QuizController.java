package com.quizapp.controller;

import com.quizapp.model.AppSettings;
import com.quizapp.model.Question;
import com.quizapp.model.QuizData;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.util.Duration;

import java.util.*;

public class QuizController {

    @FXML private Label questionLabel;
    @FXML private Label timerLabel;
    @FXML private Label progressLabel;
    @FXML private RadioButton optionA, optionB, optionC, optionD;

    private ToggleGroup group = new ToggleGroup();

    private List<Question> questions;
    private Map<Integer, List<String>> shuffledOptions = new HashMap<>();
    private List<Integer> selected = new ArrayList<>();
    private int currentIndex = 0;

    private Timeline timeline;
    private int remainingSeconds;

    private long quizStartTime;

    @FXML
    public void initialize() {
        optionA.setToggleGroup(group);
        optionB.setToggleGroup(group);
        optionC.setToggleGroup(group);
        optionD.setToggleGroup(group);

        loadQuizFromSettings();
    }

    private void loadQuizFromSettings() {
        QuizData.Difficulty d = AppSettings.getDifficulty();
        int count = AppSettings.getQuestionsPerQuiz();
        questions = new ArrayList<>(QuizData.getRandomQuestions(d, count));

        selected = new ArrayList<>(Collections.nCopies(questions.size(), -1));

        for (int i = 0; i < questions.size(); i++) {
            List<String> opts = new ArrayList<>(questions.get(i).getOptions());
            Collections.shuffle(opts);
            shuffledOptions.put(i, opts);
        }

        quizStartTime = System.currentTimeMillis();
        loadQuestion(0);
    }

    private void loadQuestion(int idx) {
        currentIndex = idx;
        Question q = questions.get(idx);
        questionLabel.setText((idx+1) + ". " + q.getText());
        List<String> opts = shuffledOptions.get(idx);
        optionA.setText(opts.get(0));
        optionB.setText(opts.get(1));
        optionC.setText(opts.get(2));
        optionD.setText(opts.get(3));
        group.selectToggle(null);

        int sel = selected.get(idx);
        if (sel != -1) {
            RadioButton[] arr = {optionA, optionB, optionC, optionD};
            arr[sel].setSelected(true);
        }

        progressLabel.setText((idx+1) + " / " + questions.size());

        if (timeline != null) {
            timeline.stop();
            timeline = null;
        }

        if (AppSettings.isTimerEnabled()) {
            remainingSeconds = AppSettings.getTimePerQuestionSeconds();
            timerLabel.setText("Timer: " + remainingSeconds + "s");
            timeline = new Timeline(new KeyFrame(Duration.seconds(1), ev -> {
                remainingSeconds--;
                timerLabel.setText("Timer: " + remainingSeconds + "s");
                if (remainingSeconds <= 0) {
                    // auto mark wrong (do nothing) and move to next
                    saveCurrentSelectionAsWrong();
                    if (currentIndex < questions.size() - 1) loadQuestion(currentIndex + 1);
                    else onSubmit();
                }
            }));
            timeline.setCycleCount(Timeline.INDEFINITE);
            timeline.play();
        } else {
            timerLabel.setText("Timer: Off");
        }
    }

    private void saveCurrentSelectionAsWrong() {
        selected.set(currentIndex, -1);
    }

    @FXML
    private void onNext() {
        saveSelection();
        if (currentIndex < questions.size() - 1) loadQuestion(currentIndex + 1);
    }

    @FXML
    private void onPrevious() {
        saveSelection();
        if (currentIndex > 0) loadQuestion(currentIndex - 1);
    }

    private void saveSelection() {
        RadioButton sel = (RadioButton) group.getSelectedToggle();
        if (sel == null) return;
        List<String> opts = shuffledOptions.get(currentIndex);
        int idx = opts.indexOf(sel.getText());
        selected.set(currentIndex, idx);
    }

    @FXML
    private void onSubmit() {
        saveSelection();
        if (timeline != null) timeline.stop();
        int score = 0;
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            String correct = q.getOptions().get(q.getCorrectIndex());
            List<String> opts = shuffledOptions.get(i);
            int sel = selected.get(i);
            if (sel != -1) {
                String chosen = opts.get(sel);
                if (chosen.equals(correct)) score++;
            }
        }
        long timeTakenMs = System.currentTimeMillis() - quizStartTime;

        QuizResultHolder.setLastScore(score);
        QuizResultHolder.setLastTotal(questions.size());
        QuizResultHolder.setLastTimeMs(timeTakenMs);
        QuizResultHolder.setLastDifficulty(AppSettings.getDifficulty().name());

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/results.fxml"));
            Parent root = loader.load();
            javafx.stage.Stage stage = (javafx.stage.Stage) questionLabel.getScene().getWindow();
            stage.getScene().setRoot(root);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
