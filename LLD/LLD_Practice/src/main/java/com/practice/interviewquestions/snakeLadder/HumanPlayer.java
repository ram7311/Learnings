package com.practice.interviewquestions.snakeLadder;

import java.util.Scanner;

public class HumanPlayer extends Player{

    private Scanner scanner;
    private Dice dice;

    public HumanPlayer(Color color, int position) {
        super(color, position);
        scanner = new Scanner(System.in);
        dice = Dice.getInstance();
    }

    @Override
    public int rollDice() {
        scanner.nextLine();// press enter to roll dice
        return dice.rollDice();
    }
}
