package strategy;

public class RuleBasedStrategy implements Strategy {

    public int[] getMove(char[][] board, char ai, char human) {

        int[] move = findWinningMove(board, ai);
        if (move != null) return move;

        move = findWinningMove(board, human);
        if (move != null) return move;

        if (board[1][1] == '\0') return new int[]{1,1};

        for(int i=0;i<3;i++)
            for(int j=0;j<3;j++)
                if(board[i][j]=='\0')
                    return new int[]{i,j};

        return null;
    }

    private int[] findWinningMove(char[][] board, char symbol){
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(board[i][j]=='\0'){
                    board[i][j]=symbol;
                    if(checkWin(board,symbol)){
                        board[i][j]='\0';
                        return new int[]{i,j};
                    }
                    board[i][j]='\0';
                }
            }
        }
        return null;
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