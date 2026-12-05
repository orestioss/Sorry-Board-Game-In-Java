package sorrygame.model.cards;

import sorrygame.model.Board;
import sorrygame.model.Pawn;

/**
 * Card 11: moves a pawn eleven squares forward or swaps two pawns.
 * <p>Invariant: this card's number is 11.</p>
 */
public class NumberElevenCard extends NumberCard{
    /**
     * Creates card 11.
     * @param description card description
     */
    public NumberElevenCard(String description) {
        super(11, description);
    }

    /**
     * Checks whether the pawn can move eleven squares forward.
     * @param pawn pawn to check
     * @param board game board
     * @return {@code true} if the forward move is legal
     * <p>Precondition: the pawn belongs to the player whose turn it is.</p>
     * <p>Postcondition: the board is unchanged.</p>
     */
    @Override
    public boolean canPlay(Pawn pawn, Board board) {return false;}

    /**
     * Moves the pawn eleven squares forward.
     * @param pawn pawn to move
     * @param board game board
     * <p>Precondition: the forward move is legal.</p>
     * <p>Postcondition: the pawn has moved.</p>
     */
    public void movePawn(Pawn pawn, Board board) {}

    /**
     * Checks whether a swap is allowed with card 11.
     * @param ownPawn pawn owned by the current player
     * @param oppPawn pawn owned by the opponent
     * @return {@code true} if the swap is allowed
     * <p>Precondition: both pawns are on the main track.</p>
     * <p>Postcondition: the positions are unchanged.</p>
     */
    public boolean canSwap(Pawn ownPawn, Pawn oppPawn) {return false;}

    /**
     * Swaps the two pawns using card 11.
     * @param ownPawn pawn owned by the current player
     * @param oppPawn pawn owned by the opponent
     * <p>Precondition: {@link #canSwap(Pawn, Pawn)} returns {@code true}.</p>
     * <p>Postcondition: the pawns swap positions. A foreign slide is activated if a pawn lands on its start.</p>
     */
    public void swap(Pawn ownPawn, Pawn oppPawn) {}
}
