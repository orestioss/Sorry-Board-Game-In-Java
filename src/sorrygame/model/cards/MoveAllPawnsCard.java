package sorrygame.model.cards;

import sorrygame.model.Board;
import sorrygame.model.Pawn;

/**
 * Card 3 or 5: moves forward every pawn that can move.
 * <p>Invariant: the number is 3 or 5.</p>
 */
public class MoveAllPawnsCard extends NumberCard {
    /**
     * Creates card 3 or 5.
     * @param number card number
     * @param description card description
     * <p>Precondition: {@code number} is 3 or 5.</p>
     */
    public MoveAllPawnsCard(int number, String description) {
        super(number, description);
    }

    /**
     * Checks whether this pawn can move with the card.
     * @param pawn pawn to check
     * @param board game board
     * @return {@code true} if the pawn can make the move
     * <p>Precondition: the pawn belongs to the player whose turn it is.</p>
     * <p>Postcondition: the board is unchanged.</p>
     */
    @Override
    public boolean canPlay(Pawn pawn, Board board) {return false;}

    /**
     * Moves this pawn forward 3 or 5 squares.
     * @param pawn pawn to move
     * @param board game board
     * <p>Precondition: this pawn can make the move.</p>
     * <p>Postcondition: the pawn has moved. The Controller checks the other pawns too.</p>
     */
    public void movePawn(Pawn pawn, Board board) {}
}
