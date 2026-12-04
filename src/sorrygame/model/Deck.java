package sorrygame.model;

import java.util.ArrayList;
import sorrygame.model.cards.Card;

public class Deck {
    //attributes
    private ArrayList<Card> drawPile;
    private ArrayList<Card> discardPile;

    //constructor
    public Deck() {
        this.drawPile = new ArrayList<>();
        this.discardPile = new ArrayList<>();
    }

    //methods
    public void initializeDeck() {}
    public Card drawCard() {return null;}
    public void discardCard(Card card) {}
    public void shuffleDrawPile() {}
    public void reshuffleDiscardPile() {}
    public boolean isEmpty() {return false;}
    public int getRemainingCards() {return 0;}
    public ArrayList<Card> getDrawPile() {return drawPile;}
    public ArrayList<Card> getDiscardPile() {return discardPile;}
}
