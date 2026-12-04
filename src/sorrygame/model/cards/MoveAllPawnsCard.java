package sorrygame.model.cards;

import sorrygame.model.Board;
import sorrygame.model.Pawn;

public class MoveAllPawnsCard extends NumberCard {
    //constructor
    public MoveAllPawnsCard(int number, String description) {
        super(number, description);
    }

    //methods
    @Override
    public boolean canPlay(Pawn pawn, Board board) {return false;}
    public void movePawn(Pawn pawn, Board board) {}
}
