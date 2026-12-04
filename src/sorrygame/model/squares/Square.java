package sorrygame.model.squares;

import sorrygame.model.Pawn;
import sorrygame.model.GameColor;

public abstract class Square {
    //attributes
    private int position;
    private GameColor color;
    private GameColor ownerColor;
    private Pawn pawn;

    //constructor
    public Square(int position, GameColor color, GameColor ownerColor) {
        this.position = position;
        this.color = color;
        this.ownerColor = ownerColor;
    }

    //methods
    public int getPosition() {return position;}
    public GameColor getColor() {return color;}
    public GameColor getOwnerColor() {return ownerColor;}
    public Pawn getPawn() {return pawn;}
    public void setPawn(Pawn pawn) {this.pawn = pawn;}
    public boolean isOccupied() {return false;}
    public boolean isAccessibleBy(GameColor playerColor) {return false;}
}
