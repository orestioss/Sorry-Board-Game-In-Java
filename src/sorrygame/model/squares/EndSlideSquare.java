package sorrygame.model.squares;

import sorrygame.model.GameColor;

/**
 * The last square of a slide.
 * <p>Invariant: it has the same slide ID and color as the other squares of its slide.</p>
 */
public class EndSlideSquare extends SlideSquare {
    /**
     * Creates the last square of a slide.
     * @param position square's position number
     * @param slideId slide ID
     * @param slideColor slide color
     * @param slideLength slide length
     * <p>Postcondition: the square belongs to the slide with this ID.</p>
     */
    public EndSlideSquare(int position, int slideId, GameColor slideColor, int slideLength) {
        super(position, slideId, slideColor, slideLength);
    }
}
