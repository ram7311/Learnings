package com.practice.interviewquestions.tictactoe;

import java.util.ArrayList;
import java.util.List;

public class GameManager {

    private static GameManager instance;
    private Board board;
    private List<Player> players;

    private Status gameStatus;

    private GameManager(){
        board = new Board();
        gameStatus = Status.IN_PROGRESS;
        players = new ArrayList<>();
    }
    public static GameManager getInstance(){
        if(instance == null) {
            instance = new GameManager();
        }
        return instance;
    }

    public void initializeGame(){
        players.add(PlayerFactory.createHumanPlayer(Symbol.X));
        players.add(PlayerFactory.createHumanPlayer(Symbol.O));
    }

    public void startGame(){
        int playerIndex= 0;
        while (gameStatus == Status.IN_PROGRESS){

            board.display();
            boolean placed = board.placeSymbol(players.get(playerIndex).makeMove(),players.get(playerIndex).symbol);
            if(!placed){
                System.out.println("Already Symbol exists in that Cell, Please try again");
                continue;
            }
            if(board.findWinner(players.get(playerIndex).symbol)) {
                System.out.println("Player "+players.get(playerIndex).symbol + " Won the Match");
                gameStatus = Status.WIN;
                break;
            }

            if(board.isFull())
            {
                System.out.println("It's draw match");
                gameStatus = Status.DRAW;
                break;
            }

            playerIndex = (playerIndex+1)% players.size();
        }
    }
}