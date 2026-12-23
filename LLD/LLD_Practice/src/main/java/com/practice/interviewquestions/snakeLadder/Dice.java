package com.practice.interviewquestions.snakeLadder;

import java.util.Random;

public class Dice {

    private static Dice instance;
    private static Random random;
    private Dice() {
        random = new Random();
    }

    public static Dice getInstance(){
        if(instance == null){
            instance = new Dice();
        }
        return instance;
    }

    public int rollDice(){
        return random.nextInt(1,7);
    }
}