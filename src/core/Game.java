package core;

public class Game {

    private Board board;
    private AIPlayer ai;

    public Game(AIPlayer ai){
        this.board = new Board();
        this.ai = ai;
    }

    public Board getBoard(){
        return board;
    }

    public AIPlayer getAI(){
        return ai;
    }
}