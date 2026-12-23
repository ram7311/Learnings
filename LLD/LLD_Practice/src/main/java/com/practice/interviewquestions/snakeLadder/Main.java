package com.practice.interviewquestions.snakeLadder;

public class Main {
    public static void main(String[] args) {
       GameManager gameManager = GameManager.getInstance();
       gameManager.initialize(2);
       gameManager.startGame();
    }
}
