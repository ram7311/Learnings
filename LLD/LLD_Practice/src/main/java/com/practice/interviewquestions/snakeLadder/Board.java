package com.practice.interviewquestions.snakeLadder;

import java.util.HashMap;
import java.util.Map;

public class Board {

    private final int size = 100;

    Map<Integer,Integer> ladders;
    Map<Integer,Integer> snakes;
    public Board(){
        ladders = new HashMap<>();
        snakes = new HashMap<>();
        addSnakes();
        addLadders();
    }

    public void makeMove(Player player, int diceValue){
        int newPosition = player.getPosition() + diceValue;
        newPosition = ladders.getOrDefault(newPosition, newPosition);
        newPosition = snakes.getOrDefault(newPosition, newPosition);
        if(newPosition <= 100) {
            player.setPosition(newPosition);
        }
    }
    public void addSnakes(){
        snakes.put(76,11);
        snakes.put(82,27);
        snakes.put(56,41);
        snakes.put(97,70);

    }
    public void addLadders(){
        ladders.put(14,63);
        ladders.put(31,71);
        ladders.put(5,27);
        ladders.put(69,74);
    }

    public int getSize() {
        return size;
    }
}
