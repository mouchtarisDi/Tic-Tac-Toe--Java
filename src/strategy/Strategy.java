package strategy;

public interface Strategy {
    int[] getMove(char[][] board, char aiSymbol, char humanSymbol);
}