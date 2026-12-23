package com.practice.interviewquestions.snakeLadder;

public class PlayerFactory {

    public static HumanPlayer createHumanPlayer(Color color, int position){
        return new HumanPlayer(color,position);
    }
}
