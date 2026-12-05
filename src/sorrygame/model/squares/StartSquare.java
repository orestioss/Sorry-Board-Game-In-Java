package sorrygame.model.squares;

import sorrygame.model.GameColor;

/**
 * The Start square where a player's two pawns begin.
 * <p>Invariant: its owner is RED or YELLOW.</p>
 */
public class StartSquare extends Square {
    /**
     * Creates a player's Start square.
     * @param position position number for Start
     * @param ownerColor color of the player who owns it
     * <p>Precondition: the color is {@code RED} or {@code YELLOW}.</p>
     * <p>Postcondition: the square color and owner are the same player.</p>
     */
    public StartSquare(int position, GameColor ownerColor) {
        super(position, ownerColor, ownerColor);
    }

}
