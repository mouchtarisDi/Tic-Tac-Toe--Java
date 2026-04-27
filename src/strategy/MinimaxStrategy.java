package strategy;

public class MinimaxStrategy implements Strategy {

    public int[] getMove(char[][] board, char ai, char human) {

        int bestScore = -1000;
        int[] move = null;

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(board[i][j]=='\0'){
                    board[i][j]=ai;
                    int score = minimax(board, 0, false, ai, human);
                    board[i][j]='\0';

                    if(score > bestScore){
                        bestScore = score;
                        move = new int[]{i,j};
                    }
                }
            }
        }
        return move;
    }

    private int minimax(char[][] board, int depth, boolean isMax, char ai, char human){

        if(checkWin(board, ai)) return 10 - depth;
        if(checkWin(board, human)) return depth - 10;
        if(isFull(board)) return 0;

        if(isMax){
            int best = -1000;
            for(int i=0;i<3;i++)
                for(int j=0;j<3;j++)
                    if(board[i][j]=='\0'){
                        board[i][j]=ai;
                        best = Math.max(best, minimax(board, depth+1,false,ai,human));
                        board[i][j]='\0';
                    }
            return best;
        } else {
            int best = 1000;
            for(int i=0;i<3;i++)
                for(int j=0;j<3;j++)
                    if(board[i][j]=='\0'){
                        board[i][j]=human;
                        best = Math.min(best, minimax(board, depth+1,true,ai,human));
                        board[i][j]='\0';
                    }
            return best;
        }
    }

    private boolean isFull(char[][] b){
        for(int i=0;i<3;i++)
            for(int j=0;j<3;j++)
                if(b[i][j]=='\0') return false;
        return true;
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