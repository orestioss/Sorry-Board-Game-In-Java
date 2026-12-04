package sorrygame.model.squares;

import sorrygame.model.GameColor;

public abstract class SlideSquare extends Square {
    //attributes
    private int slideId;
    private int slideLength;

    //constructor
    public SlideSquare(int position, int slideId, GameColor slideColor, int slideLength) {
        super(position, slideColor, null);
        this.slideId = slideId;
        this.slideLength = slideLength;
    }

    //methods
    public int getSlideId() {return slideId;}
    public GameColor getSlideColor() {return getColor();}
    public int getSlideLength() {return slideLength;}
}
