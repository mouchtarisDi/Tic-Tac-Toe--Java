package gui;

import javax.swing.*;
import java.awt.*;

import factory.StrategyFactory;
import strategy.Strategy;

import core.AIPlayer;
import core.Board;

public class ModernGameGUI extends JFrame {

    private JButton[][] buttons = new JButton[3][3];
    private Board board;
    private AIPlayer ai;

    private char human = 'X';
    private char computer = 'O';

    // 🎨 iOS-like colors
    private final Color bg = new Color(245,245,247);
    private final Color card = Color.WHITE;
    private final Color accent = new Color(0,122,255);
    private final Color text = new Color(28,28,30);

    public ModernGameGUI(){

        setUndecorated(true); // ❗ αφαιρεί default bar
        setSize(420, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        board = new Board();

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(bg);

        // 🔝 Custom Top Bar (iOS style)
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(bg);
        topBar.setBorder(BorderFactory.createEmptyBorder(10,15,10,15));

        JLabel title = new JLabel("Tic Tac Toe");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(text);

        JPanel controls = new JPanel();
        controls.setBackground(bg);

        JButton close = createCircleButton(new Color(255,95,87));
        close.addActionListener(e -> System.exit(0));

        JButton minimize = createCircleButton(new Color(255,189,46));
        minimize.addActionListener(e -> setState(JFrame.ICONIFIED));

        controls.add(minimize);
        controls.add(close);

        topBar.add(title, BorderLayout.WEST);
        topBar.add(controls, BorderLayout.EAST);

        root.add(topBar, BorderLayout.NORTH);

        // 📦 Card container
        JPanel cardPanel = new JPanel(new BorderLayout());
        cardPanel.setBackground(card);
        cardPanel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        // 🎛 Controls
        JPanel controlsPanel = new JPanel();
        controlsPanel.setBackground(card);

        String[] options = {"Rule-Based", "Minimax", "Heuristic"};
        JComboBox<String> combo = new JComboBox<>(options);

        JButton start = new JButton("Start");
        stylePrimaryButton(start);

        controlsPanel.add(combo);
        controlsPanel.add(start);

        cardPanel.add(controlsPanel, BorderLayout.NORTH);

        // 🔲 GRID
        JPanel grid = new JPanel(new GridLayout(3,3,12,12));
        grid.setBackground(card);

        Font font = new Font("Segoe UI", Font.BOLD, 40);

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){

                JButton btn = new JButton("");
                btn.setFont(font);
                btn.setFocusPainted(false);
                btn.setBackground(new Color(230,230,235));
                btn.setForeground(accent);
                btn.setBorder(BorderFactory.createEmptyBorder());

                int r=i,c=j;

                btn.addActionListener(e -> handleMove(r,c));

                // hover effect
                btn.addMouseListener(new java.awt.event.MouseAdapter() {
                    public void mouseEntered(java.awt.event.MouseEvent evt) {
                        btn.setBackground(new Color(210,210,215));
                    }
                    public void mouseExited(java.awt.event.MouseEvent evt) {
                        btn.setBackground(new Color(230,230,235));
                    }
                });

                buttons[i][j]=btn;
                grid.add(btn);
            }
        }

        cardPanel.add(grid, BorderLayout.CENTER);

        root.add(cardPanel, BorderLayout.CENTER);

        add(root);

        // start logic
        start.addActionListener(e -> {
            Strategy strategy = StrategyFactory.createStrategy(combo.getSelectedIndex()+1);
            ai = new AIPlayer(strategy);
            resetBoard();
            setButtonsEnabled(true);
        });

        setButtonsEnabled(false);
        setVisible(true);
    }

    private void handleMove(int r,int c){

        if(ai == null){
            showDialog("Press Start first");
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
            showDialog(p==human ? "You Win!" : "AI Wins!");
            resetBoard();
            return true;
        }

        if(board.isFull()){
            showDialog("Draw!");
            resetBoard();
            return true;
        }

        return false;
    }

    private void showDialog(String msg){
        JOptionPane.showMessageDialog(this, msg);
    }

    private void resetBoard(){
        board = new Board();
        for(int i=0;i<3;i++)
            for(int j=0;j<3;j++)
                buttons[i][j].setText("");
    }

    private void setButtonsEnabled(boolean enabled){
        for(int i=0;i<3;i++)
            for(int j=0;j<3;j++)
                buttons[i][j].setEnabled(enabled);
    }

    // 🎨 iOS style buttons
    private JButton createCircleButton(Color color){
        JButton btn = new JButton();
        btn.setPreferredSize(new Dimension(12,12));
        btn.setBackground(color);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder());
        return btn;
    }

    private void stylePrimaryButton(JButton btn){
        btn.setBackground(accent);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8,18,8,18));
    }
}