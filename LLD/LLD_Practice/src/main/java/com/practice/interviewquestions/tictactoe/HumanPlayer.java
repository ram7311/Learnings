package com.practice.interviewquestions.tictactoe;

import java.util.Scanner;

public class HumanPlayer extends Player{

    private Scanner scanner;

    public HumanPlayer(Symbol symbol) {
        super(symbol);
        scanner = new Scanner(System.in);
    }

    @Override
    public int[] makeMove() {
        System.out.println("Player "+symbol+" please enter row & col value");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        return new int[]{a,b};
    }
}
