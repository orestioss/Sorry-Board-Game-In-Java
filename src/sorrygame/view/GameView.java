package sorrygame.view;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

import sorrygame.model.Board;
import sorrygame.model.Player;
import sorrygame.model.cards.Card;

/**
 * The game window. It shows the current state of the Model.
 * <p>After initialization, the cards, squares, and messages shown here match the state sent by the Controller.</p>
 */
public class GameView extends JFrame {
    /** Panel where the board is shown. */
    private JPanel boardPanel;
    /** Panel for the card pile and the drawn card. */
    private JPanel cardsPanel;
    /** Button used to draw a card. */
    private JButton drawButton;
    /** Fold button, used when the player has no legal move. */
    private JButton foldButton;
    /** Button for each cell in the 16x16 grid. */
    private JButton[][] squareButtons;
    /** Shows which player has the turn. */
    private JLabel currentPlayerLabel;
    /** Shows the card that was drawn. */
    private JLabel currentCardLabel;
    /** Area for game messages. */
    private JTextArea informationArea;

    /** Creates the window. The game components are added by {@link #initializeView()}. */
    public GameView() {}

    /**
     * Creates and places the game components.
     * <p>After this method, the panels and buttons are ready to be shown and connected to the Controller.</p>
     */
    public void initializeView() {}

    /**
     * Updates the board display from the Model.
     * @param board board to display
     * <p>Precondition: the View and the board have been initialized.</p>
     * <p>Postcondition: the display shows the board positions and pawns. The Model is unchanged.</p>
     */
    public void updateBoard(Board board) {}

    /**
     * Updates the label for the player whose turn it is.
     * @param player player whose turn it is
     * <p>Postcondition: the player's name and color are shown in the window.</p>
     */
    public void updateCurrentPlayer(Player player) {}

    /**
     * Shows the card that was drawn.
     * @param card card for the current turn
     * <p>Postcondition: the card is shown in the View. The Model is unchanged.</p>
     */
    public void displayCard(Card card) {}

    /**
     * Shows a message, such as a move or fold message.
     * @param message text to show
     */
    public void displayMessage(String message) {}

    /**
     * Sets whether the player can press fold.
     * @param enabled {@code true} to enable the button
     * <p>Postcondition: the button state changes. The Model is unchanged.</p>
     */
    public void setFoldEnabled(boolean enabled) {}

    /**
     * Shows a message for the winner.
     * @param winner player who won
     * <p>Precondition: the Controller has already found the winner.</p>
     * <p>Postcondition: the winner is shown in the window.</p>
     */
    public void showWinner(Player winner) {}

    /**
     * Returns the draw button.
     * @return the button, or {@code null} before {@link #initializeView()} is called
     */
    public JButton getDrawButton() {return drawButton;}

    /**
     * Returns the fold button.
     * @return the button, or {@code null} before {@link #initializeView()} is called
     */
    public JButton getFoldButton() {return foldButton;}

    /**
     * Returns the board buttons.
     * @return the buttons, or {@code null} before {@link #initializeView()} is called
     */
    public JButton[][] getSquareButtons() {return squareButtons;}
}
