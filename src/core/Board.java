package core;

public class Board {

    private char[][] board = new char[3][3];

    public char[][] getBoard(){
        return board;
    }

    public boolean makeMove(int r, int c, char s){
        if(board[r][c]=='\0'){
            board[r][c]=s;
            return true;
        }
        return false;
    }

    public boolean checkWin(char s){
        for(int i=0;i<3;i++){
            if(board[i][0]==s && board[i][1]==s && board[i][2]==s) return true;
            if(board[0][i]==s && board[1][i]==s && board[2][i]==s) return true;
        }
        return (board[0][0]==s && board[1][1]==s && board[2][2]==s) ||
                (board[0][2]==s && board[1][1]==s && board[2][0]==s);
    }

    public boolean isFull(){
        for(int i=0;i<3;i++)
            for(int j=0;j<3;j++)
                if(board[i][j]=='\0') return false;
        return true;
    }
}