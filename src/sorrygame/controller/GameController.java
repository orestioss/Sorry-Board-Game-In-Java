package sorrygame.controller;

import sorrygame.model.Board;
import sorrygame.model.Card;
import sorrygame.model.Player;
import sorrygame.view.GameView;
import sorrygame.model.Deck;
import sorrygame.model.Pawn;

public class GameController {
    private Board board;
    private Player[] players;
    private Deck deck;
    private Player currentPlayer;
    private GameView view;
    private Player winner;

    public void initializeGame() {}
    public Card drawCard() {return null;}
    public void handleMove(Pawn pawn) {}
    public boolean checkFold() {return false;}
    public void endTurn() {}
    public boolean checkGameOver() {return false;}
    public void notifyView() {}
    public Player getCurrentPlayer() {return currentPlayer;}
    public Player getWinner() {return winner;}
}
