package com.quizapp.controller;

public class QuizResultHolder {
    private static int lastScore = 0;
    private static int lastTotal = 0;
    private static long lastTimeMs = 0;
    private static String lastDifficulty = "EASY";

    public static void setLastScore(int s) { lastScore = s; }
    public static void setLastTotal(int t) { lastTotal = t; }
    public static void setLastTimeMs(long m) { lastTimeMs = m; }
    public static void setLastDifficulty(String d) { lastDifficulty = d; }

    public static int getLastScore() { return lastScore; }
    public static int getLastTotal() { return lastTotal; }
    public static long getLastTimeMs() { return lastTimeMs; }
    public static String getLastDifficulty() { return lastDifficulty; }
}
