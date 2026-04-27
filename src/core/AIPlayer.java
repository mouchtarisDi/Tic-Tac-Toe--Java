package core;

import strategy.Strategy;

public class AIPlayer {

    private Strategy strategy;

    public AIPlayer(Strategy s){
        this.strategy = s;
    }

    public int[] play(char[][] board, char ai, char human){
        return strategy.getMove(board, ai, human);
    }
}