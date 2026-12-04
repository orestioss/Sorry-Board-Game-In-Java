package sorrygame.model.cards;


import sorrygame.model.Board;
import sorrygame.model.Pawn;

public abstract class Card {
    //atributes
    private boolean played;
    private String description;

    //constructor
    public Card(String description) {
        this.description = description;
    }

    //methods
    public abstract boolean canPlay(Pawn pawn, Board board);
    public abstract void movePawn(Pawn pawn, Board board);
    public boolean isPlayed() {
        return played;
    }
    public void setPlayed(boolean played) {
        this.played = played;
    }
    public String getDescription() {
        return description;
    }
}
