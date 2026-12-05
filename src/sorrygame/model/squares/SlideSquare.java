package sorrygame.model.squares;

import sorrygame.model.GameColor;

/**
 * Base class for the squares that make up a slide.
 * <p>Invariant: a slide has a color, an ID, and a length of 4 or 5 squares. It does not belong to a player.</p>
 */
public abstract class SlideSquare extends Square {
    /** ID shared by all squares in the same slide. */
    private int slideId;
    /** Total length of the slide: 4 or 5 squares. */
    private int slideLength;

    /**
     * Creates a square that belongs to a slide.
     * @param position square's position number
     * @param slideId slide ID
     * @param slideColor slide color
     * @param slideLength slide length
     * <p>Precondition: the color is not {@code null} and the length is 4 or 5.</p>
     * <p>Postcondition: the square has the slide's color and no player owner.</p>
     */
    public SlideSquare(int position, int slideId, GameColor slideColor, int slideLength) {
        super(position, slideColor, null);
        this.slideId = slideId;
        this.slideLength = slideLength;
    }

    /**
     * Returns the slide ID.
     * @return slide ID
     */
    public int getSlideId() {return slideId;}
    /**
     * Returns the slide color.
     * @return slide color
     */
    public GameColor getSlideColor() {return getColor();}
    /**
     * Returns the slide's total length.
     * @return slide length
     */
    public int getSlideLength() {return slideLength;}
}
