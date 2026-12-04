package sorrygame.model.squares;

import sorrygame.model.GameColor;

public class StartSlideSquare extends SlideSquare {
    //attributes
    private EndSlideSquare endSquare;

    //constructor
    public StartSlideSquare(int position, int slideId, GameColor slideColor, int slideLength) {
        super(position, slideId, slideColor, slideLength);
    }

    //methods
    public EndSlideSquare getEndSquare() {return endSquare;}
    public void setEndSquare(EndSlideSquare endSquare) {this.endSquare = endSquare;}
}
