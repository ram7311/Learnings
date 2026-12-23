package com.practice.interviewquestions.snakeLadder;

public abstract class Player {

    protected Color color;

    protected int position;

    public Player(Color color, int position){
        this.color = color;
        this.position = position;
    }

    public abstract int rollDice();

    public Color getColor() {
        return color;
    }

/*
    public void setColor(Color color) { not required as per functionality.
        this.color = color;
    }
*/

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }
}
