package sorrygame.model.squares;

import sorrygame.model.GameColor;

public class StartSquare extends Square {
    //constructor
    public StartSquare(int position, GameColor ownerColor) {
        super(position, ownerColor, ownerColor);
    }

}
