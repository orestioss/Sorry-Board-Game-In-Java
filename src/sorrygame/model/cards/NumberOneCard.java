package sorrygame.model.cards;

import sorrygame.model.Board;
import sorrygame.model.Pawn;

public class NumberOneCard extends NumberCard {
    //constructor
    public NumberOneCard(String description) {
        super(1, description);
    }

    //methods
    @Override
    public boolean canPlay(Pawn pawn, Board board) {return false;}
    public void movePawn(Pawn pawn, Board board) {}
}
