package sorrygame.view;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

import sorrygame.model.Board;
import sorrygame.model.Player;
import sorrygame.model.cards.Card;

public class GameView extends JFrame {
    //attributes
    private JPanel boardPanel;
    private JPanel cardsPanel;
    private JButton drawButton;
    private JButton foldButton;
    private JButton[][] squareButtons;
    private JLabel currentPlayerLabel;
    private JLabel currentCardLabel;
    private JTextArea informationArea;

    //constructor
    public GameView() {}

    //methods
    public void initializeView() {}
    public void updateBoard(Board board) {}
    public void updateCurrentPlayer(Player player) {}
    public void displayCard(Card card) {}
    public void displayMessage(String message) {}
    public void setFoldEnabled(boolean enabled) {}
    public void showWinner(Player winner) {}
    public JButton getDrawButton() {return drawButton;}
    public JButton getFoldButton() {return foldButton;}
    public JButton[][] getSquareButtons() {return squareButtons;}
}
