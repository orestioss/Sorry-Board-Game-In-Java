package sorrygame.model.squares;

import sorrygame.model.Pawn;
import sorrygame.model.GameColor;

/**
 * Base class for every square on the board.
 * <p>Each square has a position and color. {@code ownerColor} is {@code null} if the square does not belong to a player.</p>
 */
public abstract class Square {
    /** Unique position number assigned by the Board; it is not a row or column. */
    private int position;
    /** Color shown for the square. */
    private GameColor color;
    /** Color of the player who owns this square, if any. */
    private GameColor ownerColor;
    /** Pawn on this square, or {@code null} if it is empty. */
    private Pawn pawn;

    /**
     * Creates a square with a position, color, and optional owner.
     * @param position unique position number for the square
     * @param color square color
     * @param ownerColor owner's color, or {@code null} for a neutral square
     * <p>Precondition: the position number is valid and color is not {@code null}.</p>
     * <p>Postcondition: the square is empty.</p>
     */
    public Square(int position, GameColor color, GameColor ownerColor) {
        this.position = position;
        this.color = color;
        this.ownerColor = ownerColor;
    }

    /**
     * Returns the square's position number.
     * @return position number
     */
    public int getPosition() {return position;}
    /**
     * Returns the square's color.
     * @return square color
     */
    public GameColor getColor() {return color;}
    /**
     * Returns the square owner's color.
     * @return owner color, or {@code null} for a neutral square
     */
    public GameColor getOwnerColor() {return ownerColor;}
    /**
     * Returns the pawn on this square.
     * @return the pawn, or {@code null} if the square is empty
     */
    public Pawn getPawn() {return pawn;}

    /**
     * Sets the pawn on this square.
     * @param pawn pawn to place, or {@code null} to empty the square
     * <p>Postcondition: the square refers to the given pawn.</p>
     */
    public void setPawn(Pawn pawn) {this.pawn = pawn;}

    /**
     * Checks whether a pawn is on this square.
     * @return {@code true} if the square is occupied
     * <p>Postcondition: the square is unchanged.</p>
     */
    public boolean isOccupied() {return false;}

    /**
     * Checks whether a player can enter this square.
     * @param playerColor player's color
     * @return {@code true} if the player can enter
     * <p>Postcondition: the square is unchanged.</p>
     */
    public boolean isAccessibleBy(GameColor playerColor) {return false;}
}
