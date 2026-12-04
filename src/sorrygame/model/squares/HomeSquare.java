package sorrygame.model.squares;

import sorrygame.model.GameColor;

public class HomeSquare extends Square {
    //constructor
    public HomeSquare(int position, GameColor ownerColor) {
        super(position, ownerColor, ownerColor);
    }

}
