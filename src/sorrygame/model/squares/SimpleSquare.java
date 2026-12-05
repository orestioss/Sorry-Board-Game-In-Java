package sorrygame.model.squares;

import sorrygame.model.GameColor;

/**
 * A simple white square on the track with no owner.
 * <p>Invariant: its color is WHITE and it has no owner.</p>
 */
public class SimpleSquare extends Square {
    /**
     * Creates a simple square.
     * @param position square's position number
     * <p>Postcondition: the square is white and neutral.</p>
     */
    public SimpleSquare(int position) {
        super(position, GameColor.WHITE, null);
    }

}
