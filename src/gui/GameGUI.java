package gui;

import javax.swing.*;
import java.awt.*;

import factory.StrategyFactory;
import strategy.Strategy;

import core.AIPlayer;
import core.Board;

public class GameGUI extends JFrame {

    private JButton[][] buttons = new JButton[3][3];
    private Board board;
    private AIPlayer ai;

    private char human = 'X';
    private char computer = 'O';

    public GameGUI() {

        setTitle("Tic Tac Toe");
        setSize(400, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        board = new Board();

        JPanel top = new JPanel();
        String[] options = {"Rule-Based", "Minimax", "Heuristic"};
        JComboBox<String> combo = new JComboBox<>(options);
        JButton start = new JButton("Start");

        top.add(combo);
        top.add(start);

        add(top, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(3,3));
        Font font = new Font("Arial", Font.BOLD, 40);

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                JButton btn = new JButton("");
                btn.setFont(font);

                int r=i,c=j;
                btn.addActionListener(e -> handleMove(r,c));

                buttons[i][j]=btn;
                grid.add(btn);
            }
        }

        add(grid, BorderLayout.CENTER);

        start.addActionListener(e -> {
            Strategy strategy = StrategyFactory.createStrategy(combo.getSelectedIndex()+1);
            ai = new AIPlayer(strategy);
            resetBoard();
        });

        setVisible(true);
    }

    private void handleMove(int r,int c){

        if (ai == null) {
            JOptionPane.showMessageDialog(this, "Press Start Game first!");
            return;
        }

        if(board.getBoard()[r][c] != '\0') return;

        board.makeMove(r,c,human);
        buttons[r][c].setText(String.valueOf(human));

        if(endCheck(human)) return;

        int[] move = ai.play(board.getBoard(), computer, human);

        board.makeMove(move[0], move[1], computer);
        buttons[move[0]][move[1]].setText(String.valueOf(computer));

        endCheck(computer);
    }

    private boolean endCheck(char p){

        if(board.checkWin(p)){
            JOptionPane.showMessageDialog(this,
                    p==human ? "YOU WIN!" : "AI WINS!");
            resetBoard();
            return true;
        }

        if(board.isFull()){
            JOptionPane.showMessageDialog(this,"DRAW!");
            resetBoard();
            return true;
        }

        return false;
    }

    private void resetBoard(){
        board = new Board();
        for(int i=0;i<3;i++)
            for(int j=0;j<3;j++)
                buttons[i][j].setText("");
    }
}