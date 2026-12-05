package sorrygame.model.cards;

import sorrygame.model.Board;
import sorrygame.model.Pawn;

/**
 * Card 4: moves one pawn four squares backward.
 * <p>Invariant: this card's number is 4.</p>
 */
public class NumberFourCard extends NumberCard {
    /**
     * Creates card 4.
     * @param description card description
     */
    public NumberFourCard(String description) {
        super(4, description);
    }

    /**
     * Checks whether the pawn can move four steps backward.
     * @param pawn pawn to check
     * @param board game board
     * @return {@code true} if the move is legal
     * <p>Precondition: the pawn belongs to the player whose turn it is.</p>
     * <p>Postcondition: the board is unchanged.</p>
     */
    @Override
    public boolean canPlay(Pawn pawn, Board board) {return false;}

    /**
     * Makes the four-square backward move.
     * @param pawn pawn to move
     * @param board game board
     * <p>Precondition: the move is legal.</p>
     * <p>Postcondition: the pawn is four squares back or has moved out of its Safety Zone.</p>
     */
    public void movePawn(Pawn pawn, Board board) {}
}
