package com.quizapp.model;

public class AppSettings {
    private static QuizData.Difficulty difficulty = QuizData.Difficulty.EASY;
    private static int questionsPerQuiz = 10;
    private static boolean timerEnabled = true;
    private static int timePerQuestionSeconds = 20;

    public static QuizData.Difficulty getDifficulty() { return difficulty; }
    public static void setDifficulty(QuizData.Difficulty d) { difficulty = d; }

    public static int getQuestionsPerQuiz() { return questionsPerQuiz; }
    public static void setQuestionsPerQuiz(int n) { questionsPerQuiz = n; }

    public static boolean isTimerEnabled() { return timerEnabled; }
    public static void setTimerEnabled(boolean b) { timerEnabled = b; }

    public static int getTimePerQuestionSeconds() { return timePerQuestionSeconds; }
    public static void setTimePerQuestionSeconds(int s) { timePerQuestionSeconds = s; }
}
