package sorrygame.model;

import sorrygame.model.squares.Square;

public class Pawn {
    //attributes
    private Player owner;
    private Square currentSquare;

    //constructor
    public Pawn(Player owner) {
        this.owner = owner;
    }

    //methods
    public Player getOwner() {return owner;}
    public Square getCurrentSquare() {return currentSquare;}
    public void setCurrentSquare(Square currentSquare) {this.currentSquare = currentSquare;}
    public boolean isAtStart() {return false;}
    public boolean isAtHome() {return false;}
    public boolean isOnMainTrack() {return false;}
    public boolean isInSafetyZone() {return false;}
}
