package sorrygame.controller;

import sorrygame.model.Board;
import sorrygame.model.Deck;
import sorrygame.model.Pawn;
import sorrygame.model.Player;
import sorrygame.model.cards.Card;
import sorrygame.view.GameView;

/**
 * Connects the Model with the View and manages the flow of the game.
 * <p>After {@link #initializeGame()}, there are two players, a deck, and a board. When the game ends,
 * {@code winner} is one of the players.</p>
 */
public class GameController {
    /** Board and pawn positions. */
    private Board board;
    /** Players in the game. */
    private Player[] players;
    /** Deck and card piles. */
    private Deck deck;
    /** Player whose turn it is. */
    private Player currentPlayer;
    /** Card drawn for the current turn. */
    private Card currentCard;
    /** Game window. */
    private GameView view;
    /** Winner, or {@code null} while the game is still running. */
    private Player winner;
    /** Current player's index in the {@code players} array. */
    private int currentPlayerIndex;
    /** Shows whether the game has ended. */
    private boolean gameOver;

    /** Creates the controller. The game is set up by {@link #initializeGame()}. */
    public GameController() {}

    /**
     * Sets up the game, players, board, deck, and View.
     * <p>Postcondition: one player has the turn, there is no winner, and the game is active.</p>
     */
    public void initializeGame() {}

    /**
     * Draws a card for the player whose turn it is.
     * @return the card that was drawn
     * <p>Precondition: the game has been initialized and has not ended.</p>
     * <p>Postcondition: the card is saved as {@code currentCard} and can be shown in the View.</p>
     */
    public Card drawCard() {return null;}

    /**
     * Handles a move using {@code currentCard} and the selected pawn.
     * @param pawn pawn owned by the current player
     * <p>Precondition: a card has been drawn and the pawn belongs to the current player.</p>
     * <p>Postcondition: if the move is legal, the Model is updated, the winner is checked, and the View is refreshed.</p>
     */
    public void handleMove(Pawn pawn) {}

    /**
     * Handles a swap with card 11 or Sorry!.
     * @param ownPawn pawn owned by the current player
     * @param oppPawn pawn owned by the opponent
     * <p>Precondition: the current card allows a swap and the move is legal.</p>
     * <p>Postcondition: the Model is updated and the View shows the new positions.</p>
     */
    public void handleSwap(Pawn ownPawn, Pawn oppPawn) {}

    /**
     * Handles splitting the seven steps between two pawns.
     * @param pawn1 first pawn
     * @param steps1 steps for the first pawn
     * @param pawn2 second pawn
     * @param steps2 steps for the second pawn
     * <p>Precondition: the card is 7, both pawns belong to the current player, and the positive step counts add up to 7.</p>
     * <p>Postcondition: if the move is legal, both pawns move.</p>
     */
    public void handleSplitMove(Pawn pawn1, int steps1, Pawn pawn2, int steps2) {}

    /**
     * Folds and ends the turn according to the card that was drawn.
     * <p>Precondition: {@link #checkFold()} returns {@code true}.</p>
     * <p>Postcondition: the card is discarded and the turn continues or changes according to the rules.</p>
     */
    public void fold() {}

    /**
     * Checks whether the player is allowed to fold.
     * @return {@code true} if there is no required move or the card allows a choice
     * <p>Precondition: a card has been drawn.</p>
     * <p>Postcondition: the game state is unchanged.</p>
     */
    public boolean checkFold() {return false;}

    /**
     * Checks whether the current card has any legal move.
     * @return {@code true} if the player can make at least one move
     * <p>Precondition: there is a current player and a current card.</p>
     * <p>Postcondition: the Model is unchanged.</p>
     */
    public boolean hasAnyLegalMove() {return false;}

    /**
     * Finishes the current action, discards the card, and moves the game forward.
     * <p>Precondition: a move or fold has been made.</p>
     * <p>Postcondition: the same player plays again if the card was 2; otherwise the turn changes.</p>
     */
    public void endTurn() {}

    /**
     * Passes the turn to the next player unless the game has ended.
     * <p>Precondition: the game has been initialized.</p>
     * <p>Postcondition: the next player becomes the current player.</p>
     */
    public void changePlayer() {}

    /**
     * Checks whether a player has brought both pawns Home.
     * @return {@code true} if there is a winner
     * <p>Postcondition: if a winner is found, {@code winner} and {@code gameOver} are updated and
     * {@code game.state: X winner} is printed in the terminal.</p>
     */
    public boolean checkGameOver() {return false;}

    /**
     * Sends the current Model state to the View.
     * <p>Precondition: the View and Model have been initialized.</p>
     * <p>Postcondition: the View shows the current game state.</p>
     */
    public void notifyView() {}

    /**
     * Returns the player whose turn it is.
     * @return the current player
     */
    public Player getCurrentPlayer() {return currentPlayer;}

    /**
     * Returns the card that was drawn.
     * @return the current card, or {@code null} if no card has been drawn
     */
    public Card getCurrentCard() {return currentCard;}

    /**
     * Returns the winner.
     * @return the winner, or {@code null} while the game is still running
     */
    public Player getWinner() {return winner;}
}
