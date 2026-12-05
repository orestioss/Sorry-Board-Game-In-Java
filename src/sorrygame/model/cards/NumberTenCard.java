package sorrygame.model.cards;

import sorrygame.model.Board;
import sorrygame.model.Pawn;
import sorrygame.model.Player;

/**
 * Card 10: moves a pawn 10 squares forward or one square backward.
 * <p>Invariant: this card's number is 10.</p>
 */
public class NumberTenCard extends NumberCard{
    /**
     * Creates card 10.
     * @param description card description
     */
    public NumberTenCard(String description) {
        super(10, description);
    }

    /**
     * Checks whether the pawn can move 10 squares forward or one square backward.
     * @param pawn pawn to check
     * @param board game board
     * @return {@code true} if the pawn has a legal move
     * <p>Precondition: the pawn belongs to the player whose turn it is.</p>
     * <p>Postcondition: the board is unchanged.</p>
     */
    @Override
    public boolean canPlay(Pawn pawn, Board board) {return false;}

    /**
     * Makes the selected move for card 10.
     * @param pawn pawn to move
     * @param board game board
     * <p>Precondition: the chosen forward or backward move is legal.</p>
     * <p>Postcondition: the pawn has moved as chosen.</p>
     */
    public void movePawn(Pawn pawn, Board board) {}

    /**
     * Checks whether none of the player's pawns can move 10 squares forward.
     * @param player player whose turn it is
     * @param board game board
     * @return {@code true} if a backward move must be considered
     * <p>Precondition: the player and board have been initialized.</p>
     * <p>Postcondition: the game state is unchanged.</p>
     */
    public boolean mustMoveBackward(Player player, Board board) {return false;}
}
