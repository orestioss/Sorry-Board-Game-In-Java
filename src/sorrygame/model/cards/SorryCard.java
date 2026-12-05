package sorrygame.model.cards;

import sorrygame.model.Board;
import sorrygame.model.Pawn;

/**
 * Sorry! card: moves one of our pawns out of Start and sends an opponent's pawn back to its Start.
 * <p>Invariant: this card has no number.</p>
 */
public class SorryCard extends Card{
    /**
     * Creates a Sorry! card.
     * @param description card description
     */
    public SorryCard(String description) {
        super(description);
    }

    /**
     * Checks whether the Sorry! move can be made with our pawn.
     * @param pawn our pawn on Start
     * @param board game board
     * @return {@code true} if a Sorry! move is possible
     * <p>Precondition: our pawn is at Start.</p>
     * <p>Postcondition: the board is unchanged.</p>
     */
    @Override
    public boolean canPlay(Pawn pawn, Board board) {return false;}

    /**
     * Makes the Sorry! move with the selected opponent pawn.
     * @param pawn our pawn that starts at Start
     * @param board game board
     * <p>Precondition: an opponent's pawn on the main track has been selected.</p>
     * <p>Postcondition: our pawn takes its place and the opponent's pawn returns to Start.</p>
     */
    public void movePawn(Pawn pawn, Board board) {}

    /**
     * Checks whether the two pawns can be exchanged with Sorry!.
     * @param ownPawn our pawn on Start
     * @param oppPawn opponent's pawn on the main track
     * @return {@code true} if the exchange is allowed
     * <p>Postcondition: the positions are unchanged.</p>
     */
    public boolean canSwap(Pawn ownPawn, Pawn oppPawn) {return false;}

    /**
     * Makes the Sorry! exchange and sends the opponent's pawn back to Start.
     * @param ownPawn our pawn from Start
     * @param oppPawn opponent's pawn
     * <p>Precondition: {@link #canSwap(Pawn, Pawn)} returns {@code true}.</p>
     * <p>Postcondition: our pawn takes its place and the opponent's pawn goes to Start.</p>
     */
    public void swap(Pawn ownPawn, Pawn oppPawn) {}
}
