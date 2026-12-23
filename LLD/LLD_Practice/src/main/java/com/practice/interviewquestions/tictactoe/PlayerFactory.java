package com.practice.interviewquestions.tictactoe;

public class PlayerFactory {
    public static Player createHumanPlayer(Symbol symbol){
        return new HumanPlayer(symbol);
    }
}
