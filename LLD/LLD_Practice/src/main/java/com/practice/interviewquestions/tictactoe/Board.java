package com.practice.interviewquestions.tictactoe;

public class Board {

    private static final int size=3;
    private Cell[][] grid;

    public Board(){
        grid = new Cell[size][size];
        initialize();

    }

    private void initialize(){
        for (int i = 0; i <size ; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = new Cell(Symbol.EMPTY);
            }
        }
    }
    public void display(){
        for (int i = 0; i <size ; i++) {
            System.out.print("|");
            for (int j = 0; j < size; j++) {
                Symbol s= grid[i][j].getSymbol();
                System.out.print(((s == Symbol.EMPTY)?" ": s)+" |");
            }
            System.out.print("\n----------\n");
        }

    }

    public boolean placeSymbol(int[] position, Symbol symbol){

        if(position[0] <= 2&&position[1] <= 2 && grid[position[0]][position[1]].getSymbol() == Symbol.EMPTY){
            grid[position[0]][position[1]].setSymbol(symbol);
            return true;
        }
        return false;

    }

    public boolean isFull(){
        for (int i = 0; i <size ; i++) {
            for (int j = 0; j < size; j++) {
                if(grid[i][j].getSymbol() == Symbol.EMPTY)
                    return false;
            }
        }
        return true;
    }
    public boolean findWinner(Symbol symbol){

        for (int i = 0; i < size; i++) {
            if(grid[i][0].getSymbol() == symbol &&
                    grid[i][1].getSymbol() == symbol &&
                    grid[i][2].getSymbol() == symbol)
                return true;
        }

        for (int i = 0; i < size; i++) {
            if(grid[0][i].getSymbol() == symbol &&
                    grid[1][i].getSymbol() == symbol &&
                    grid[2][i].getSymbol() == symbol)
                return true;
        }

            if(grid[0][0].getSymbol() == symbol &&
               grid[1][1].getSymbol() == symbol &&
               grid[2][2].getSymbol() == symbol)
                return true;

        if(grid[0][2].getSymbol() == symbol &&
                grid[1][1].getSymbol() == symbol &&
                grid[2][0].getSymbol() == symbol)
            return true;

        return false;
    }

}