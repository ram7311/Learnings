package com.practice.interviewquestions.snakeLadder;

import java.util.ArrayList;
import java.util.List;

public class GameManager {

    private static GameManager instance;

    private Board board;

    private List<Player> players;
    private GameStatus gameStatus;
    private int playerIndex = 0;


    private GameManager(){
        board = new Board();
        players = new ArrayList<>();
        gameStatus = GameStatus.IN_PROGRESS;
    }

    public static GameManager getInstance(){
        if(instance == null){
            instance = new GameManager();
        }
        return instance;
    }

    public void initialize(int numberOfPlayers) {

        Color[] colors = Color.values();

        if (numberOfPlayers > colors.length) {
            throw new IllegalArgumentException(
                    "Max players allowed: " + colors.length
            );
        }

        for (int i = 0; i < numberOfPlayers; i++) {
            players.add(PlayerFactory.createHumanPlayer(colors[i], 0));
        }
    }


    public void startGame(){

        while (gameStatus == GameStatus.IN_PROGRESS){
            Player player = players.get(playerIndex);

            System.out.println(player.getColor()+" ROLL DICE NOW !");
            int diceValue = player.rollDice();
            board.makeMove(player , diceValue);
            System.out.println(player.getColor()+" You Got ---> "+diceValue);
            System.out.println(player.getColor()+" Your Position ---> "+player.getPosition());
            if(player.getPosition() == board.getSize()){
                System.out.println("Player " + player.color + " won the game");
                gameStatus = GameStatus.WIN;
                break;
            }
            playerIndex = (playerIndex+1)%players.size();
        }
    }


}
