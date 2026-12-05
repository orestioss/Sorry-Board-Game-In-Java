package sorrygame.model.cards;

import sorrygame.model.Board;
import sorrygame.model.Pawn;

/**
 * Card 7: moves one pawn seven squares or splits the steps between two pawns.
 * <p>Invariant: this card's number is 7. It cannot move a pawn out of Start.</p>
 */
public class NumberSevenCard extends NumberCard{
    /**
     * Creates card 7.
     * @param description card description
     */
    public NumberSevenCard(String description) {
        super(7, description);
    }

    /**
     * Checks whether a pawn can move seven squares forward.
     * @param pawn pawn to check
     * @param board game board
     * @return {@code true} if the move is legal
     * <p>Precondition: the pawn is already out of Start.</p>
     * <p>Postcondition: the board is unchanged.</p>
     */
    @Override
    public boolean canPlay(Pawn pawn, Board board) {return false;}

    /**
     * Moves the selected pawn seven squares forward.
     * @param pawn pawn to move
     * @param board game board
     * <p>Precondition: the pawn can move seven squares.</p>
     * <p>Postcondition: the pawn has moved.</p>
     */
    public void movePawn(Pawn pawn, Board board) {}

    /**
     * Checks whether the seven steps can be split between two pawns.
     * @param pawn1 first pawn
     * @param steps1 steps for the first pawn
     * @param pawn2 second pawn
     * @param steps2 steps for the second pawn
     * @param board game board
     * @return {@code true} if the split move is legal
     * <p>Precondition: both pawns belong to the same player, neither is at Start, and the positive step counts add up to 7.</p>
     * <p>Postcondition: the board is unchanged.</p>
     */
    public boolean canSplitMove(Pawn pawn1, int steps1, Pawn pawn2, int steps2, Board board) {return false;}

    /**
     * Makes the split move using all seven steps.
     * @param pawn1 first pawn
     * @param steps1 steps for the first pawn
     * @param pawn2 second pawn
     * @param steps2 steps for the second pawn
     * @param board game board
     * <p>Precondition: {@link #canSplitMove(Pawn, int, Pawn, int, Board)} returns {@code true}.</p>
     * <p>Postcondition: both pawns move in the given order.</p>
     */
    public void splitMove(Pawn pawn1, int steps1, Pawn pawn2, int steps2, Board board) {}
}
