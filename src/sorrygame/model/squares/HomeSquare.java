package sorrygame.model.squares;

import sorrygame.model.GameColor;

/**
 * The Home square where a player's two pawns must arrive.
 * <p>Invariant: its owner is RED or YELLOW.</p>
 */
public class HomeSquare extends Square {
    /**
     * Creates a player's Home square.
     * @param position position number for Home
     * @param ownerColor color of the player who owns it
     * <p>Precondition: the color is {@code RED} or {@code YELLOW}.</p>
     * <p>Postcondition: the square has the player's color and owner.</p>
     */
    public HomeSquare(int position, GameColor ownerColor) {
        super(position, ownerColor, ownerColor);
    }

}
