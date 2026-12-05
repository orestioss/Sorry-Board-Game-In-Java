package sorrygame.model.squares;

import sorrygame.model.GameColor;

/**
 * One of the five protected squares before a player's Home.
 * <p>Invariant: its owner is RED or YELLOW and its zone index is from 0 to 4.</p>
 */
public class SafetyZoneSquare extends Square {
    /** Index of this square inside the Safety Zone. */
    private int zonePosition;

    /**
     * Creates a square in a player's Safety Zone.
     * @param position square's position number on the board
     * @param zonePosition index inside the zone, from 0 to 4
     * @param ownerColor color of the player who owns it
     * <p>Precondition: {@code zonePosition} is from 0 to 4 and the color is {@code RED} or {@code YELLOW}.</p>
     * <p>Postcondition: the square is set as part of the player's zone.</p>
     */
    public SafetyZoneSquare(int position, int zonePosition, GameColor ownerColor) {
        super(position, ownerColor, ownerColor);
        this.zonePosition = zonePosition;
    }

    /**
     * Returns this square's index in the Safety Zone.
     * @return index from 0 to 4
     */
    public int getZonePosition() {return zonePosition;}
}
