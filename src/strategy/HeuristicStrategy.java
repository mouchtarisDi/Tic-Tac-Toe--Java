package strategy;

public class HeuristicStrategy implements Strategy {

    public int[] getMove(char[][] board, char ai, char human) {

        int bestScore = -1000;
        int[] bestMove = null;

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(board[i][j]=='\0'){
                    board[i][j]=ai;
                    int score = evaluate(board, ai, human);
                    board[i][j]='\0';

                    if(score > bestScore){
                        bestScore = score;
                        bestMove = new int[]{i,j};
                    }
                }
            }
        }
        return bestMove;
    }

    private int evaluate(char[][] b, char ai, char human){
        if(checkWin(b, ai)) return 10;
        if(checkWin(b, human)) return -10;
        return 0;
    }

    private boolean checkWin(char[][] b, char s){
        for(int i=0;i<3;i++){
            if(b[i][0]==s && b[i][1]==s && b[i][2]==s) return true;
            if(b[0][i]==s && b[1][i]==s && b[2][i]==s) return true;
        }
        return (b[0][0]==s && b[1][1]==s && b[2][2]==s) ||
                (b[0][2]==s && b[1][1]==s && b[2][0]==s);
    }
}