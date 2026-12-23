package com.practice.interviewquestions.tictactoe;

public class Main {
    public static void main(String[] args) {
        GameManager gameManager = GameManager.getInstance();
        gameManager.initializeGame();
        gameManager.startGame();
    }
}
