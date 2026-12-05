package sorrygame.model;

import sorrygame.model.squares.Square;

/**
 * A pawn that belongs to a player and occupies a square on the board.
 * <p>After the game is set up, the pawn has one owner and its position matches the square that contains it.</p>
 */
public class Pawn {
    /** Player who owns the pawn. */
    private Player owner;
    /** Square where the pawn is located. */
    private Square currentSquare;

    /**
     * Creates a pawn for a player.
     * @param owner player who owns the pawn
     * <p>Precondition: owner is not {@code null}.</p>
     * <p>Postcondition: the pawn is linked to its owner. Its square is set when the board is initialized.</p>
     */
    public Pawn(Player owner) {
        this.owner = owner;
    }

    /**
     * Returns the pawn's owner.
     * @return player who owns this pawn
     * <p>Postcondition: the pawn is unchanged.</p>
     */
    public Player getOwner() {return owner;}
    /**
     * Returns the square where the pawn is located.
     * @return current square, or {@code null} before the pawn is placed on the board
     * <p>Postcondition: the pawn is unchanged.</p>
     */
    public Square getCurrentSquare() {return currentSquare;}

    /**
     * Sets the pawn's square.
     * @param currentSquare new square
     * <p>Precondition: the square is valid for this player.</p>
     * <p>Postcondition: the pawn points to the new square. The Board also updates the squares.</p>
     */
    public void setCurrentSquare(Square currentSquare) {this.currentSquare = currentSquare;}

    /**
     * Checks whether the pawn is at its owner's Start.
     * @return {@code true} if it is at Start
     */
    public boolean isAtStart() {return false;}

    /**
     * Checks whether the pawn is at its owner's Home.
     * @return {@code true} if it is at Home
     */
    public boolean isAtHome() {return false;}

    /**
     * Checks whether the pawn is on the main track.
     * @return {@code true} if it is on the main track
     */
    public boolean isOnMainTrack() {return false;}

    /**
     * Checks whether the pawn is in its Safety Zone.
     * @return {@code true} if it is in the Safety Zone
     */
    public boolean isInSafetyZone() {return false;}
}
