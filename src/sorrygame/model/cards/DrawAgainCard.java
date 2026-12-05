package sorrygame.model.cards;

import sorrygame.model.Board;
import sorrygame.model.Pawn;

/**
 * Card 8 or 12: moves one pawn forward or lets the player draw another card.
 * <p>Invariant: the number is 8 or 12.</p>
 */
public class DrawAgainCard extends NumberCard{
    /**
     * Creates card 8 or 12.
     * @param number card number
     * @param description card description
     * <p>Precondition: {@code number} is 8 or 12.</p>
     */
    public DrawAgainCard(int number, String description) {
        super(number, description);
    }

    /**
     * Checks whether the pawn can move by the card's number.
     * @param pawn pawn to check
     * @param board game board
     * @return {@code true} if the move is legal
     * <p>Postcondition: the board is unchanged.</p>
     */
    @Override
    public boolean canPlay(Pawn pawn, Board board) {return false;}

    /**
     * Makes the move if the player did not choose to draw another card.
     * @param pawn pawn to move
     * @param board game board
     * <p>Precondition: the player chose to move and the move is legal.</p>
     * <p>Postcondition: the pawn moves 8 or 12 squares forward.</p>
     */
    public void movePawn(Pawn pawn, Board board) {}
}
