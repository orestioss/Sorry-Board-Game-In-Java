package sorrygame.model.squares;

import sorrygame.model.GameColor;

/**
 * The first square of a slide.
 * <p>Invariant: after the board is initialized, its end square belongs to the same slide.</p>
 */
public class StartSlideSquare extends SlideSquare {
    /** Square where the slide ends. */
    private EndSlideSquare endSquare;

    /**
     * Creates the first square of a slide.
     * @param position position number of the first square
     * @param slideId slide ID
     * @param slideColor slide color
     * @param slideLength slide length
     * <p>Postcondition: the start is created, but the end is set separately.</p>
     */
    public StartSlideSquare(int position, int slideId, GameColor slideColor, int slideLength) {
        super(position, slideId, slideColor, slideLength);
    }

    /**
     * Returns the slide's end square.
     * @return the end square, or {@code null} before it is set
     */
    public EndSlideSquare getEndSquare() {return endSquare;}

    /**
     * Links the start square to the end of the slide.
     * @param endSquare end square of the same slide
     * <p>Precondition: the end square has the same {@code slideId} and color.</p>
     * <p>Postcondition: the end square is stored in this start square.</p>
     */
    public void setEndSquare(EndSlideSquare endSquare) {this.endSquare = endSquare;}
}
