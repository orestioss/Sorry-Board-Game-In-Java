package sorrygame.model.cards;

import sorrygame.model.Board;
import sorrygame.model.Pawn;

/**
 * Card 2: moves a pawn two squares forward or takes it out of Start, and gives the player another turn.
 * <p>Invariant: this card's number is 2.</p>
 */
public class NumberTwoCard extends NumberCard {
    /**
     * Creates card 2.
     * @param description card description
     */
    public NumberTwoCard(String description) {
        super(2, description);
    }

    /**
     * Checks whether the pawn can leave Start or move two squares.
     * @param pawn pawn to check
     * @param board game board
     * @return {@code true} if there is a legal move
     * <p>Precondition: the pawn belongs to the player whose turn it is.</p>
     * <p>Postcondition: the board is unchanged.</p>
     */
    @Override
    public boolean canPlay(Pawn pawn, Board board) {return false;}

    /**
     * Makes the move for card 2.
     * @param pawn pawn to move
     * @param board game board
     * <p>Precondition: the selected move is legal.</p>
     * <p>Postcondition: the pawn moves and the same player gets another turn.</p>
     */
    public void movePawn(Pawn pawn, Board board) {}

    /**
     * Checks whether the card gives another turn.
     * @return always {@code true} for card 2
     * <p>Postcondition: the game state is unchanged.</p>
     */
    public boolean playAgain() {return true;}
}
