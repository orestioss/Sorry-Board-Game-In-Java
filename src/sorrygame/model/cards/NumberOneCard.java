package sorrygame.model.cards;

import sorrygame.model.Board;
import sorrygame.model.Pawn;

/**
 * Card 1: moves a pawn out of Start or moves it one square forward.
 * <p>Invariant: this card's number is 1.</p>
 */
public class NumberOneCard extends NumberCard {
    /**
     * Creates card 1.
     * @param description card description
     */
    public NumberOneCard(String description) {
        super(1, description);
    }

    /**
     * Checks whether the pawn can leave Start or move one step forward.
     * @param pawn pawn to check
     * @param board game board
     * @return {@code true} if the pawn has a legal move
     * <p>Precondition: the pawn belongs to the player whose turn it is.</p>
     * <p>Postcondition: the board is unchanged.</p>
     */
    @Override
    public boolean canPlay(Pawn pawn, Board board) {return false;}

    /**
     * Makes the selected move for card 1.
     * @param pawn pawn to move or take out of Start
     * @param board game board
     * <p>Precondition: card 1 allows the move.</p>
     * <p>Postcondition: the pawn is in its new square.</p>
     */
    public void movePawn(Pawn pawn, Board board) {}
}
